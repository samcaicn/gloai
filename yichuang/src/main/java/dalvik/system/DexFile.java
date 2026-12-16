package dalvik.system;

import android.annotation.SystemApi;
import android.system.ErrnoException;
import dalvik.annotation.optimization.ReachabilitySensitive;
import dalvik.system.DexPathList;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.List;
import libcore.io.Libcore;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class DexFile {

    @Deprecated
    public static final int DEX2OAT_FOR_BOOT_IMAGE = 2;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    @Deprecated
    public static final int DEX2OAT_FOR_FILTER = 3;

    @Deprecated
    public static final int DEX2OAT_FROM_SCRATCH = 1;
    public static final long ENFORCE_READ_ONLY_JAVA_DCL = 218865702;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    @Deprecated
    public static final int NO_DEXOPT_NEEDED = 0;

    @ReachabilitySensitive
    private Object mCookie;
    private final String mFileName;
    private Object mInternalCookie;

    private static native boolean closeDexFile(Object obj);

    private static native Class defineClassNative(String str, ClassLoader classLoader, Object obj, DexFile dexFile) throws ClassNotFoundException, NoClassDefFoundError;

    /* JADX INFO: Access modifiers changed from: private */
    public static native String[] getClassNameList(Object obj);

    private static native String[] getDexFileOptimizationStatus(String str, String str2) throws FileNotFoundException;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native String[] getDexFileOutputPaths(String str, String str2) throws FileNotFoundException;

    public static native String getDexFileStatus(String str, String str2) throws FileNotFoundException;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    @Deprecated
    public static native int getDexOptNeeded(String str, String str2, String str3, String str4, boolean z, boolean z2) throws FileNotFoundException, IOException;

    public static native String getNonProfileGuidedCompilerFilter(String str);

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native String getSafeModeCompilerFilter(String str);

    private static native long getStaticSizeOfDexFile(Object obj);

    private static native boolean isBackedByOatFile(Object obj);

    @Deprecated
    public static native boolean isDexOptNeeded(String str) throws FileNotFoundException, IOException;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native boolean isOptimizedCompilerFilter(String str);

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native boolean isProfileGuidedCompilerFilter(String str);

    public static native boolean isReadOnlyJavaDclEnforced();

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native boolean isValidCompilerFilter(String str);

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native boolean isVerifiedCompilerFilter(String str);

    private static native Object openDexFileNative(String str, String str2, int i, ClassLoader classLoader, DexPathList.Element[] elementArr);

    private static native Object openInMemoryDexFilesNative(ByteBuffer[] byteBufferArr, byte[][] bArr, int[] iArr, int[] iArr2, ClassLoader classLoader, DexPathList.Element[] elementArr);

    private static native void setTrusted(Object obj);

    private static native void verifyInBackgroundNative(Object obj, ClassLoader classLoader);

    @Deprecated
    public DexFile(File file) throws IOException {
        this(file.getPath());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DexFile(File file, ClassLoader loader, DexPathList.Element[] elements) throws IOException {
        this(file.getPath(), loader, elements);
    }

    @Deprecated
    public DexFile(String fileName) throws IOException {
        this(fileName, (ClassLoader) null, (DexPathList.Element[]) null);
    }

    DexFile(String fileName, ClassLoader loader, DexPathList.Element[] elements) throws IOException {
        this.mCookie = openDexFile(fileName, null, 0, loader, elements);
        this.mInternalCookie = this.mCookie;
        this.mFileName = fileName;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DexFile(ByteBuffer[] bufs, ClassLoader loader, DexPathList.Element[] elements) throws IOException {
        this.mCookie = openInMemoryDexFiles(bufs, loader, elements);
        this.mInternalCookie = this.mCookie;
        this.mFileName = null;
    }

    private DexFile(String sourceName, String outputName, int flags, ClassLoader loader, DexPathList.Element[] elements) throws IOException {
        if (outputName != null) {
            try {
                String parent = new File(outputName).getParent();
                if (Libcore.os.getuid() != Libcore.os.stat(parent).st_uid) {
                    throw new IllegalArgumentException("Optimized data directory " + parent + " is not owned by the current user. Shared storage cannot protect your application from code injection attacks.");
                }
            } catch (ErrnoException e) {
            }
        }
        this.mCookie = openDexFile(sourceName, outputName, flags, loader, elements);
        this.mInternalCookie = this.mCookie;
        this.mFileName = sourceName;
    }

    @Deprecated
    public static DexFile loadDex(String sourcePathName, String outputPathName, int flags) throws IOException {
        return loadDex(sourcePathName, outputPathName, flags, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static DexFile loadDex(String sourcePathName, String outputPathName, int flags, ClassLoader loader, DexPathList.Element[] elements) throws IOException {
        return new DexFile(sourcePathName, outputPathName, flags, loader, elements);
    }

    @Deprecated
    public String getName() {
        return this.mFileName;
    }

    public String toString() {
        if (this.mFileName != null) {
            return getName();
        }
        return "InMemoryDexFile[cookie=" + Arrays.toString((long[]) this.mCookie) + "]";
    }

    @Deprecated
    public void close() throws IOException {
        if (this.mInternalCookie != null) {
            if (closeDexFile(this.mInternalCookie)) {
                this.mInternalCookie = null;
            }
            this.mCookie = null;
        }
    }

    @Deprecated
    public Class loadClass(String name, ClassLoader loader) {
        String slashName = name.replace('.', '/');
        return loadClassBinaryName(slashName, loader, null);
    }

    public Class loadClassBinaryName(String name, ClassLoader loader, List<Throwable> suppressed) {
        return defineClass(name, loader, this.mCookie, this, suppressed);
    }

    private static Class defineClass(String name, ClassLoader loader, Object cookie, DexFile dexFile, List<Throwable> suppressed) {
        try {
            Class result = defineClassNative(name, loader, cookie, dexFile);
            return result;
        } catch (ClassNotFoundException e) {
            if (suppressed == null) {
                return null;
            }
            suppressed.add(e);
            return null;
        } catch (NoClassDefFoundError e2) {
            if (suppressed == null) {
                return null;
            }
            suppressed.add(e2);
            return null;
        }
    }

    @Deprecated
    public Enumeration<String> entries() {
        return new DFEnum(this);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    private static class DFEnum implements Enumeration<String> {
        private int mIndex = 0;
        private String[] mNameList;

        DFEnum(DexFile df) {
            this.mNameList = DexFile.getClassNameList(df.mCookie);
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.mIndex < this.mNameList.length;
        }

        @Override // java.util.Enumeration
        public String nextElement() {
            String[] strArr = this.mNameList;
            int i = this.mIndex;
            this.mIndex = i + 1;
            return strArr[i];
        }
    }

    protected void finalize() throws Throwable {
        try {
            if (this.mInternalCookie != null && !closeDexFile(this.mInternalCookie)) {
                throw new AssertionError("Failed to close dex file in finalizer.");
            }
            this.mInternalCookie = null;
            this.mCookie = null;
        } finally {
            super.finalize();
        }
    }

    private static Object openDexFile(String sourceName, String outputName, int flags, ClassLoader loader, DexPathList.Element[] elements) throws IOException {
        String absolutePath;
        String absolutePath2 = new File(sourceName).getAbsolutePath();
        if (outputName == null) {
            absolutePath = null;
        } else {
            absolutePath = new File(outputName).getAbsolutePath();
        }
        return openDexFileNative(absolutePath2, absolutePath, flags, loader, elements);
    }

    private static Object openInMemoryDexFiles(ByteBuffer[] bufs, ClassLoader loader, DexPathList.Element[] elements) throws IOException {
        byte[][] arrays = new byte[bufs.length];
        int[] starts = new int[bufs.length];
        int[] ends = new int[bufs.length];
        for (int i = 0; i < bufs.length; i++) {
            arrays[i] = bufs[i].isDirect() ? null : bufs[i].array();
            starts[i] = bufs[i].position();
            ends[i] = bufs[i].limit();
        }
        return openInMemoryDexFilesNative(bufs, arrays, starts, ends, loader, elements);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void verifyInBackground(ClassLoader classLoader) {
        verifyInBackgroundNative(this.mCookie, classLoader);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isBackedByOatFile() {
        return isBackedByOatFile(this.mCookie);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setTrusted() {
        setTrusted(this.mCookie);
    }

    public static int getDexOptNeeded(String fileName, String instructionSet, String compilerFilter, boolean newProfile, boolean downgrade) throws FileNotFoundException, IOException {
        return getDexOptNeeded(fileName, instructionSet, compilerFilter, null, newProfile, downgrade);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public static final class OptimizationInfo {
        private final String reason;
        private final String status;

        private OptimizationInfo(String status, String reason) {
            this.status = status;
            this.reason = reason;
        }

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        public String getStatus() {
            return this.status;
        }

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        public String getReason() {
            return this.reason;
        }

        public boolean isVerified() {
            return DexFile.isVerifiedCompilerFilter(this.status);
        }

        public boolean isOptimized() {
            return DexFile.isOptimizedCompilerFilter(this.status);
        }

        public boolean isFullyCompiled() {
            return DexFile.isOptimizedCompilerFilter(this.status) && !DexFile.isProfileGuidedCompilerFilter(this.status);
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    @Deprecated
    public static OptimizationInfo getDexFileOptimizationInfo(String fileName, String instructionSet) throws FileNotFoundException {
        String[] status = getDexFileOptimizationStatus(fileName, instructionSet);
        return new OptimizationInfo(status[0], status[1]);
    }

    public long getStaticSizeOfDexFile() {
        return getStaticSizeOfDexFile(this.mCookie);
    }
}
