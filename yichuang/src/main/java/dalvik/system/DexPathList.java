package dalvik.system;

import android.system.ErrnoException;
import android.system.OsConstants;
import android.system.StructStat;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import libcore.io.ClassPathURLStreamHandler;
import libcore.io.IoUtils;
import libcore.io.Libcore;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class DexPathList {
    private static final String DEX_SUFFIX = ".dex";
    private static final String zipSeparator = "!/";
    private final ClassLoader definingContext;
    private Element[] dexElements;
    private IOException[] dexElementsSuppressedExceptions;
    private final List<File> nativeLibraryDirectories;
    NativeLibraryElement[] nativeLibraryPathElements;
    private final List<File> systemNativeLibraryDirectories;

    private List<File> getAllNativeLibraryDirectories() {
        List<File> allNativeLibraryDirectories = new ArrayList<>(this.nativeLibraryDirectories);
        allNativeLibraryDirectories.addAll(this.systemNativeLibraryDirectories);
        return allNativeLibraryDirectories;
    }

    public DexPathList(ClassLoader definingContext, String librarySearchPath) {
        if (definingContext == null) {
            throw new NullPointerException("definingContext == null");
        }
        this.definingContext = definingContext;
        this.nativeLibraryDirectories = splitPaths(librarySearchPath, false);
        this.systemNativeLibraryDirectories = splitPaths(System.getProperty("java.library.path"), true);
        this.nativeLibraryPathElements = makePathElements(getAllNativeLibraryDirectories());
    }

    public DexPathList(ClassLoader definingContext, String dexPath, String librarySearchPath, File optimizedDirectory) {
        this(definingContext, dexPath, librarySearchPath, optimizedDirectory, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DexPathList(ClassLoader definingContext, String dexPath, String librarySearchPath, File optimizedDirectory, boolean isTrusted) {
        if (definingContext == null) {
            throw new NullPointerException("definingContext == null");
        }
        if (dexPath == null) {
            throw new NullPointerException("dexPath == null");
        }
        if (optimizedDirectory != null) {
            if (!optimizedDirectory.exists()) {
                throw new IllegalArgumentException("optimizedDirectory doesn't exist: " + optimizedDirectory);
            }
            if (!optimizedDirectory.canRead() || !optimizedDirectory.canWrite()) {
                throw new IllegalArgumentException("optimizedDirectory not readable/writable: " + optimizedDirectory);
            }
        }
        this.definingContext = definingContext;
        ArrayList<IOException> suppressedExceptions = new ArrayList<>();
        this.dexElements = makeDexElements(splitDexPath(dexPath), optimizedDirectory, suppressedExceptions, definingContext, isTrusted);
        this.nativeLibraryDirectories = splitPaths(librarySearchPath, false);
        this.systemNativeLibraryDirectories = splitPaths(System.getProperty("java.library.path"), true);
        this.nativeLibraryPathElements = makePathElements(getAllNativeLibraryDirectories());
        if (suppressedExceptions.size() > 0) {
            this.dexElementsSuppressedExceptions = (IOException[]) suppressedExceptions.toArray(new IOException[suppressedExceptions.size()]);
        } else {
            this.dexElementsSuppressedExceptions = null;
        }
        for (Element element : this.dexElements) {
            if (element.dexFile != null && !element.dexFile.isBackedByOatFile()) {
                element.dexFile.verifyInBackground(definingContext);
            }
        }
    }

    public String toString() {
        return "DexPathList[" + Arrays.toString(this.dexElements) + ",nativeLibraryDirectories=" + Arrays.toString(getAllNativeLibraryDirectories().toArray()) + "]";
    }

    public List<File> getNativeLibraryDirectories() {
        return this.nativeLibraryDirectories;
    }

    public void addDexPath(String dexPath, File optimizedDirectory) {
        addDexPath(dexPath, optimizedDirectory, false);
    }

    public void addDexPath(String dexPath, File optimizedDirectory, boolean isTrusted) {
        IOException[] iOExceptionArr;
        List<IOException> suppressedExceptionList = new ArrayList<>();
        Element[] newElements = makeDexElements(splitDexPath(dexPath), optimizedDirectory, suppressedExceptionList, this.definingContext, isTrusted);
        if (newElements != null && newElements.length > 0) {
            this.dexElements = (Element[]) concat(Element.class, this.dexElements, newElements);
        }
        if (suppressedExceptionList.size() > 0) {
            IOException[] newSuppExceptions = (IOException[]) suppressedExceptionList.toArray(new IOException[suppressedExceptionList.size()]);
            if (this.dexElementsSuppressedExceptions != null) {
                iOExceptionArr = (IOException[]) concat(IOException.class, this.dexElementsSuppressedExceptions, newSuppExceptions);
            } else {
                iOExceptionArr = newSuppExceptions;
            }
            this.dexElementsSuppressedExceptions = iOExceptionArr;
        }
    }

    private static <T> T[] concat(Class<T> cls, T[] tArr, T[] tArr2) {
        T[] tArr3 = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, tArr.length + tArr2.length));
        System.arraycopy(tArr, 0, tArr3, 0, tArr.length);
        System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
        return tArr3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void initByteBufferDexPath(ByteBuffer[] dexFiles) {
        if (dexFiles == null) {
            throw new NullPointerException("dexFiles == null");
        }
        if (Arrays.stream(dexFiles).anyMatch(new Predicate() { // from class: dalvik.system.DexPathList$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return DexPathList.lambda$initByteBufferDexPath$0((ByteBuffer) obj);
            }
        })) {
            throw new NullPointerException("dexFiles contains a null Buffer!");
        }
        if (this.dexElements != null || this.dexElementsSuppressedExceptions != null) {
            throw new IllegalStateException("Should only be called once");
        }
        List<IOException> suppressedExceptions = new ArrayList<>();
        try {
            DexFile dex = new DexFile(dexFiles, this.definingContext, (Element[]) null);
            this.dexElements = new Element[]{new Element(dex)};
        } catch (IOException suppressed) {
            System.logE("Unable to load dex files", suppressed);
            suppressedExceptions.add(suppressed);
            this.dexElements = new Element[0];
        }
        if (suppressedExceptions.size() > 0) {
            this.dexElementsSuppressedExceptions = (IOException[]) suppressedExceptions.toArray(new IOException[suppressedExceptions.size()]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$initByteBufferDexPath$0(ByteBuffer v) {
        return v == null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void maybeRunBackgroundVerification(ClassLoader loader) {
        for (Element element : this.dexElements) {
            if (element.dexFile != null && !element.dexFile.isBackedByOatFile()) {
                element.dexFile.verifyInBackground(loader);
            }
        }
    }

    private static List<File> splitDexPath(String path) {
        return splitPaths(path, false);
    }

    private static List<File> splitPaths(String searchPath, boolean directoriesOnly) {
        int i;
        StructStat sb;
        List<File> result = new ArrayList<>();
        if (searchPath != null) {
            String[] split = searchPath.split(File.pathSeparator);
            int length = split.length;
            while (i < length) {
                String path = split[i];
                if (directoriesOnly) {
                    try {
                        sb = Libcore.os.stat(path);
                    } catch (ErrnoException e) {
                    }
                    i = OsConstants.S_ISDIR(sb.st_mode) ? 0 : i + 1;
                }
                result.add(new File(path));
            }
        }
        return result;
    }

    public static Element[] makeInMemoryDexElements(ByteBuffer[] dexFiles, List<IOException> suppressedExceptions) {
        int elementPos;
        IOException suppressed;
        DexFile dex;
        Element[] elements = new Element[dexFiles.length];
        int elementPos2 = 0;
        for (ByteBuffer buf : dexFiles) {
            try {
                dex = new DexFile(new ByteBuffer[]{buf}, (ClassLoader) null, (Element[]) null);
                elementPos = elementPos2 + 1;
            } catch (IOException e) {
                elementPos = elementPos2;
                suppressed = e;
            }
            try {
                elements[elementPos2] = new Element(dex);
            } catch (IOException e2) {
                suppressed = e2;
                System.logE("Unable to load dex file: " + buf, suppressed);
                suppressedExceptions.add(suppressed);
                elementPos2 = elementPos;
            }
            elementPos2 = elementPos;
        }
        if (elementPos2 != elements.length) {
            return (Element[]) Arrays.copyOf(elements, elementPos2);
        }
        return elements;
    }

    private static Element[] makeDexElements(List<File> files, File optimizedDirectory, List<IOException> suppressedExceptions, ClassLoader loader) {
        return makeDexElements(files, optimizedDirectory, suppressedExceptions, loader, false);
    }

    private static Element[] makeDexElements(List<File> files, File optimizedDirectory, List<IOException> suppressedExceptions, ClassLoader loader, boolean isTrusted) {
        int elementsPos;
        IOException suppressed;
        Element[] elements = new Element[files.size()];
        int elementsPos2 = 0;
        for (File file : files) {
            if (file.isDirectory()) {
                elements[elementsPos2] = new Element(file);
                elementsPos2++;
            } else if (file.isFile()) {
                String name = file.getName();
                DexFile dex = null;
                if (name.endsWith(DEX_SUFFIX)) {
                    try {
                        dex = loadDexFile(file, optimizedDirectory, loader, elements);
                        if (dex != null) {
                            elementsPos = elementsPos2 + 1;
                            try {
                                elements[elementsPos2] = new Element(dex, null);
                                elementsPos2 = elementsPos;
                            } catch (IOException e) {
                                suppressed = e;
                                System.logE("Unable to load dex file: " + file, suppressed);
                                suppressedExceptions.add(suppressed);
                                elementsPos2 = elementsPos;
                                if (dex != null) {
                                    dex.setTrusted();
                                }
                            }
                        }
                    } catch (IOException e2) {
                        elementsPos = elementsPos2;
                        suppressed = e2;
                    }
                } else {
                    try {
                        dex = loadDexFile(file, optimizedDirectory, loader, elements);
                    } catch (IOException suppressed2) {
                        suppressedExceptions.add(suppressed2);
                    }
                    if (dex == null) {
                        elements[elementsPos2] = new Element(file);
                        elementsPos2++;
                    } else {
                        elements[elementsPos2] = new Element(dex, file);
                        elementsPos2++;
                    }
                }
                if (dex != null && isTrusted) {
                    dex.setTrusted();
                }
            } else {
                System.logW("ClassLoader referenced unknown path: " + file);
            }
        }
        if (elementsPos2 != elements.length) {
            return (Element[]) Arrays.copyOf(elements, elementsPos2);
        }
        return elements;
    }

    private static DexFile loadDexFile(File file, File optimizedDirectory, ClassLoader loader, Element[] elements) throws IOException {
        if (optimizedDirectory == null) {
            return new DexFile(file, loader, elements);
        }
        String optimizedPath = optimizedPathFor(file, optimizedDirectory);
        return DexFile.loadDex(file.getPath(), optimizedPath, 0, loader, elements);
    }

    private static String optimizedPathFor(File path, File optimizedDirectory) {
        String fileName = path.getName();
        if (!fileName.endsWith(DEX_SUFFIX)) {
            int lastDot = fileName.lastIndexOf(".");
            if (lastDot < 0) {
                fileName = fileName + DEX_SUFFIX;
            } else {
                StringBuilder sb = new StringBuilder(lastDot + 4);
                sb.append((CharSequence) fileName, 0, lastDot);
                sb.append(DEX_SUFFIX);
                fileName = sb.toString();
            }
        }
        File result = new File(optimizedDirectory, fileName);
        return result.getPath();
    }

    private static Element[] makePathElements(List<File> files, File optimizedDirectory, List<IOException> suppressedExceptions) {
        return makeDexElements(files, optimizedDirectory, suppressedExceptions, null);
    }

    private static NativeLibraryElement[] makePathElements(List<File> files) {
        NativeLibraryElement[] elements = new NativeLibraryElement[files.size()];
        int elementsPos = 0;
        for (File file : files) {
            String path = file.getPath();
            if (path.contains(zipSeparator)) {
                String[] split = path.split(zipSeparator, 2);
                File zip = new File(split[0]);
                String dir = split[1];
                elements[elementsPos] = new NativeLibraryElement(zip, dir);
                elementsPos++;
            } else if (file.isDirectory()) {
                elements[elementsPos] = new NativeLibraryElement(file);
                elementsPos++;
            }
        }
        if (elementsPos != elements.length) {
            return (NativeLibraryElement[]) Arrays.copyOf(elements, elementsPos);
        }
        return elements;
    }

    public Class<?> findClass(String name, List<Throwable> suppressed) {
        for (Element element : this.dexElements) {
            Class<?> clazz = element.findClass(name, this.definingContext, suppressed);
            if (clazz != null) {
                return clazz;
            }
        }
        if (this.dexElementsSuppressedExceptions != null) {
            suppressed.addAll(Arrays.asList(this.dexElementsSuppressedExceptions));
            return null;
        }
        return null;
    }

    public URL findResource(String name) {
        for (Element element : this.dexElements) {
            URL url = element.findResource(name);
            if (url != null) {
                return url;
            }
        }
        return null;
    }

    public Enumeration<URL> findResources(String name) {
        ArrayList<URL> result = new ArrayList<>();
        for (Element element : this.dexElements) {
            URL url = element.findResource(name);
            if (url != null) {
                result.add(url);
            }
        }
        return Collections.enumeration(result);
    }

    public String findLibrary(String libraryName) {
        String fileName = System.mapLibraryName(libraryName);
        for (NativeLibraryElement element : this.nativeLibraryPathElements) {
            String path = element.findNativeLibrary(fileName);
            if (path != null) {
                return path;
            }
        }
        return null;
    }

    List<String> getDexPaths() {
        List<String> dexPaths = new ArrayList<>();
        for (Element e : this.dexElements) {
            String dexPath = e.getDexPath();
            if (dexPath != null) {
                dexPaths.add(dexPath);
            }
        }
        return dexPaths;
    }

    public void addNativePath(Collection<String> libPaths) {
        if (libPaths.isEmpty()) {
            return;
        }
        List<File> libFiles = new ArrayList<>(libPaths.size());
        for (String path : libPaths) {
            libFiles.add(new File(path));
        }
        ArrayList<NativeLibraryElement> newPaths = new ArrayList<>(this.nativeLibraryPathElements.length + libPaths.size());
        newPaths.addAll(Arrays.asList(this.nativeLibraryPathElements));
        for (NativeLibraryElement element : makePathElements(libFiles)) {
            if (!newPaths.contains(element)) {
                newPaths.add(element);
            }
        }
        this.nativeLibraryPathElements = (NativeLibraryElement[]) newPaths.toArray(new NativeLibraryElement[newPaths.size()]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public static class Element {
        private final DexFile dexFile;
        private boolean initialized;
        private final File path;
        private final Boolean pathIsDirectory;
        private ClassPathURLStreamHandler urlHandler;

        public Element(DexFile dexFile, File dexZipPath) {
            if (dexFile == null && dexZipPath == null) {
                throw new NullPointerException("Either dexFile or path must be non-null");
            }
            this.dexFile = dexFile;
            this.path = dexZipPath;
            this.pathIsDirectory = this.path == null ? null : Boolean.valueOf(this.path.isDirectory());
        }

        public Element(DexFile dexFile) {
            this(dexFile, null);
        }

        public Element(File path) {
            this(null, path);
        }

        @Deprecated
        public Element(File dir, boolean isDirectory, File zip, DexFile dexFile) {
            this(dir != null ? null : dexFile, dir != null ? dir : zip);
            System.err.println("Warning: Using deprecated Element constructor. Do not use internal APIs, this constructor will be removed in the future.");
            if (dir != null && (zip != null || dexFile != null)) {
                throw new IllegalArgumentException("Using dir and zip|dexFile no longer supported.");
            }
            if (isDirectory) {
                if (zip != null || dexFile != null) {
                    throw new IllegalArgumentException("Unsupported argument combination.");
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String getDexPath() {
            if (this.path != null) {
                if (this.path.isDirectory()) {
                    return null;
                }
                return this.path.getAbsolutePath();
            }
            if (this.dexFile != null) {
                return this.dexFile.getName();
            }
            return null;
        }

        public String toString() {
            if (this.dexFile == null) {
                return (this.pathIsDirectory.booleanValue() ? "directory \"" : "zip file \"") + this.path + "\"";
            }
            if (this.path == null) {
                return "dex file \"" + this.dexFile + "\"";
            }
            return "zip file \"" + this.path + "\"";
        }

        public synchronized void maybeInit() {
            if (this.initialized) {
                return;
            }
            if (this.path == null || this.pathIsDirectory.booleanValue()) {
                this.initialized = true;
                return;
            }
            try {
                this.urlHandler = new ClassPathURLStreamHandler(this.path.getPath(), false);
            } catch (IOException ioe) {
                System.logE("Unable to open zip file: " + this.path, ioe);
                this.urlHandler = null;
            }
            this.initialized = true;
        }

        public Class<?> findClass(String name, ClassLoader definingContext, List<Throwable> suppressed) {
            if (this.dexFile != null) {
                return this.dexFile.loadClassBinaryName(name, definingContext, suppressed);
            }
            return null;
        }

        public URL findResource(String name) {
            maybeInit();
            if (this.urlHandler != null) {
                return this.urlHandler.getEntryUrlOrNull(name);
            }
            if (this.path != null && this.path.isDirectory()) {
                File resourceFile = new File(this.path, name);
                if (resourceFile.exists()) {
                    try {
                        return resourceFile.toURI().toURL();
                    } catch (MalformedURLException ex) {
                        throw new RuntimeException(ex);
                    }
                }
                return null;
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public static class NativeLibraryElement {
        private boolean initialized;
        private final File path;
        private ClassPathURLStreamHandler urlHandler;
        private final String zipDir;

        public NativeLibraryElement(File dir) {
            this.path = dir;
            this.zipDir = null;
        }

        public NativeLibraryElement(File zip, String zipDir) {
            this.path = zip;
            this.zipDir = zipDir;
            if (zipDir == null) {
                throw new IllegalArgumentException();
            }
        }

        public String toString() {
            if (this.zipDir == null) {
                return "directory \"" + this.path + "\"";
            }
            return "zip file \"" + this.path + "\"" + (!this.zipDir.isEmpty() ? ", dir \"" + this.zipDir + "\"" : "");
        }

        public synchronized void maybeInit() {
            if (this.initialized) {
                return;
            }
            if (this.zipDir == null) {
                this.initialized = true;
                return;
            }
            try {
                this.urlHandler = new ClassPathURLStreamHandler(this.path.getPath(), false);
            } catch (IOException ioe) {
                System.logE("Unable to open zip file: " + this.path, ioe);
                this.urlHandler = null;
            }
            this.initialized = true;
        }

        public String findNativeLibrary(String name) {
            maybeInit();
            if (this.zipDir == null) {
                String entryPath = new File(this.path, name).getPath();
                if (IoUtils.canOpenReadOnly(entryPath)) {
                    return entryPath;
                }
                return null;
            }
            if (this.urlHandler != null) {
                String entryName = this.zipDir + '/' + name;
                if (this.urlHandler.isEntryStored(entryName)) {
                    return this.path.getPath() + DexPathList.zipSeparator + entryName;
                }
                return null;
            }
            return null;
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof NativeLibraryElement)) {
                return false;
            }
            NativeLibraryElement that = (NativeLibraryElement) o;
            return Objects.equals(this.path, that.path) && Objects.equals(this.zipDir, that.zipDir);
        }

        public int hashCode() {
            return Objects.hash(this.path, this.zipDir);
        }
    }
}
