package dalvik.system;

import android.annotation.SystemApi;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import sun.misc.CompoundEnumeration;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public class BaseDexClassLoader extends ClassLoader {
    private static volatile Reporter reporter = null;
    private final DexPathList pathList;
    protected final ClassLoader[] sharedLibraryLoaders;
    protected final ClassLoader[] sharedLibraryLoadersAfter;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public interface Reporter {
        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        void report(Map<String, String> map);
    }

    private native String[] computeClassLoaderContextsNative();

    public BaseDexClassLoader(String dexPath, File optimizedDirectory, String librarySearchPath, ClassLoader parent) {
        this(dexPath, librarySearchPath, parent, null, null, false);
    }

    public BaseDexClassLoader(String dexPath, File optimizedDirectory, String librarySearchPath, ClassLoader parent, boolean isTrusted) {
        this(dexPath, librarySearchPath, parent, null, null, isTrusted);
    }

    public BaseDexClassLoader(String dexPath, String librarySearchPath, ClassLoader parent, ClassLoader[] libraries) {
        this(dexPath, librarySearchPath, parent, libraries, null, false);
    }

    public BaseDexClassLoader(String dexPath, String librarySearchPath, ClassLoader parent, ClassLoader[] libraries, ClassLoader[] librariesAfter) {
        this(dexPath, librarySearchPath, parent, libraries, librariesAfter, false);
    }

    public BaseDexClassLoader(String dexPath, String librarySearchPath, ClassLoader parent, ClassLoader[] sharedLibraryLoaders, ClassLoader[] sharedLibraryLoadersAfter, boolean isTrusted) {
        super(parent);
        ClassLoader[] classLoaderArr;
        if (sharedLibraryLoaders == null) {
            classLoaderArr = null;
        } else {
            classLoaderArr = (ClassLoader[]) Arrays.copyOf(sharedLibraryLoaders, sharedLibraryLoaders.length);
        }
        this.sharedLibraryLoaders = classLoaderArr;
        this.pathList = new DexPathList(this, dexPath, librarySearchPath, null, isTrusted);
        this.sharedLibraryLoadersAfter = sharedLibraryLoadersAfter != null ? (ClassLoader[]) Arrays.copyOf(sharedLibraryLoadersAfter, sharedLibraryLoadersAfter.length) : null;
        this.pathList.maybeRunBackgroundVerification(this);
        reportClassLoaderChain();
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void reportClassLoaderChain() {
        if (reporter == null) {
            return;
        }
        String[] classPathAndClassLoaderContexts = computeClassLoaderContextsNative();
        if (classPathAndClassLoaderContexts.length == 0) {
            return;
        }
        Map<String, String> dexFileMapping = new HashMap<>(classPathAndClassLoaderContexts.length / 2);
        for (int i = 0; i < classPathAndClassLoaderContexts.length; i += 2) {
            dexFileMapping.put(classPathAndClassLoaderContexts[i], classPathAndClassLoaderContexts[i + 1]);
        }
        reporter.report(Collections.unmodifiableMap(dexFileMapping));
    }

    public BaseDexClassLoader(ByteBuffer[] dexFiles, String librarySearchPath, ClassLoader parent) {
        super(parent);
        this.sharedLibraryLoaders = null;
        this.sharedLibraryLoadersAfter = null;
        this.pathList = new DexPathList(this, librarySearchPath);
        this.pathList.initByteBufferDexPath(dexFiles);
        this.pathList.maybeRunBackgroundVerification(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.lang.ClassLoader
    public Class<?> findClass(String name) throws ClassNotFoundException {
        if (this.sharedLibraryLoaders != null) {
            ClassLoader[] classLoaderArr = this.sharedLibraryLoaders;
            int length = classLoaderArr.length;
            for (int i = 0; i < length; i++) {
                ClassLoader loader = classLoaderArr[i];
                try {
                    return loader.loadClass(name);
                } catch (ClassNotFoundException e) {
                }
            }
        }
        List<Throwable> suppressedExceptions = new ArrayList<>();
        Class c = this.pathList.findClass(name, suppressedExceptions);
        if (c != null) {
            return c;
        }
        if (this.sharedLibraryLoadersAfter != null) {
            for (ClassLoader loader2 : this.sharedLibraryLoadersAfter) {
                try {
                    return loader2.loadClass(name);
                } catch (ClassNotFoundException e2) {
                }
            }
        }
        if (c == null) {
            ClassNotFoundException cnfe = new ClassNotFoundException("Didn't find class \"" + name + "\" on path: " + this.pathList);
            for (Throwable t : suppressedExceptions) {
                cnfe.addSuppressed(t);
            }
            throw cnfe;
        }
        return c;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void addDexPath(String dexPath) {
        addDexPath(dexPath, false);
    }

    public void addDexPath(String dexPath, boolean isTrusted) {
        this.pathList.addDexPath(dexPath, null, isTrusted);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void addNativePath(Collection<String> libPaths) {
        this.pathList.addNativePath(libPaths);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.lang.ClassLoader
    public URL findResource(String name) {
        if (this.sharedLibraryLoaders != null) {
            for (ClassLoader loader : this.sharedLibraryLoaders) {
                URL url = loader.getResource(name);
                if (url != null) {
                    return url;
                }
            }
        }
        URL url2 = this.pathList.findResource(name);
        if (url2 != null) {
            return url2;
        }
        if (this.sharedLibraryLoadersAfter != null) {
            for (ClassLoader loader2 : this.sharedLibraryLoadersAfter) {
                URL url22 = loader2.getResource(name);
                if (url22 != null) {
                    return url22;
                }
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.lang.ClassLoader
    public Enumeration<URL> findResources(String name) {
        Enumeration<URL> myResources = this.pathList.findResources(name);
        if (this.sharedLibraryLoaders == null && this.sharedLibraryLoadersAfter == null) {
            return myResources;
        }
        int sharedLibraryLoadersCount = this.sharedLibraryLoaders != null ? this.sharedLibraryLoaders.length : 0;
        int sharedLibraryLoadersAfterCount = this.sharedLibraryLoadersAfter != null ? this.sharedLibraryLoadersAfter.length : 0;
        Enumeration<URL>[] tmp = new Enumeration[sharedLibraryLoadersCount + sharedLibraryLoadersAfterCount + 1];
        int i = 0;
        while (i < sharedLibraryLoadersCount) {
            try {
                tmp[i] = this.sharedLibraryLoaders[i].getResources(name);
            } catch (IOException e) {
            }
            i++;
        }
        int i2 = i + 1;
        tmp[i] = myResources;
        for (int j = 0; j < sharedLibraryLoadersAfterCount; j++) {
            try {
                tmp[i2] = this.sharedLibraryLoadersAfter[j].getResources(name);
            } catch (IOException e2) {
            }
            i2++;
        }
        return new CompoundEnumeration(tmp);
    }

    @Override // java.lang.ClassLoader
    public String findLibrary(String name) {
        return this.pathList.findLibrary(name);
    }

    @Override // java.lang.ClassLoader
    @Deprecated
    protected synchronized Package getPackage(String name) {
        if (name != null) {
            if (!name.isEmpty()) {
                Package pack = super.getPackage(name);
                if (pack == null) {
                    pack = definePackage(name, "Unknown", "0.0", "Unknown", "Unknown", "0.0", "Unknown", null);
                }
                return pack;
            }
        }
        return null;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public String getLdLibraryPath() {
        StringBuilder result = new StringBuilder();
        for (File directory : this.pathList.getNativeLibraryDirectories()) {
            if (result.length() > 0) {
                result.append(':');
            }
            result.append(directory);
        }
        return result.toString();
    }

    public String toString() {
        return getClass().getName() + "[" + this.pathList + "]";
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void setReporter(Reporter newReporter) {
        reporter = newReporter;
    }

    public static Reporter getReporter() {
        return reporter;
    }
}
