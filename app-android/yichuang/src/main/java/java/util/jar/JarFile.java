package java.util.jar;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.CodeSigner;
import java.security.cert.Certificate;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Spliterators;
import java.util.jar.JarVerifier;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import sun.misc.IOUtils;
import sun.security.util.ManifestEntryVerifier;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class JarFile extends ZipFile {
    private static final char[] CLASSPATH_CHARS = {'c', 'l', 'a', 's', 's', '-', 'p', 'a', 't', 'h'};
    private static final int[] CLASSPATH_LASTOCC = new int[128];
    private static final int[] CLASSPATH_OPTOSFT = new int[10];
    public static final String MANIFEST_NAME = "META-INF/MANIFEST.MF";
    private volatile boolean hasCheckedSpecialAttributes;
    private boolean hasClassPathAttribute;
    private JarVerifier jv;
    private boolean jvInitialized;
    private JarEntry manEntry;
    private Manifest manifest;
    private boolean verify;

    private native String[] getMetaInfEntryNames();

    public JarFile(String name) throws IOException {
        this(new File(name), true, 1);
    }

    public JarFile(String name, boolean verify) throws IOException {
        this(new File(name), verify, 1);
    }

    public JarFile(File file) throws IOException {
        this(file, true, 1);
    }

    public JarFile(File file, boolean verify) throws IOException {
        this(file, verify, 1);
    }

    public JarFile(File file, boolean verify, int mode) throws IOException {
        this(file, true, verify, mode);
    }

    public JarFile(String name, boolean enableZipPathValidator, boolean verify) throws IOException {
        this(new File(name), enableZipPathValidator, verify, 1);
    }

    public JarFile(File file, boolean enableZipPathValidator, boolean verify, int mode) throws IOException {
        super(file, mode, enableZipPathValidator);
        this.verify = verify;
    }

    public Manifest getManifest() throws IOException {
        return getManifestFromReference();
    }

    private synchronized Manifest getManifestFromReference() throws IOException {
        Manifest man;
        JarEntry manEntry;
        man = this.manifest;
        if (man == null && (manEntry = getManEntry()) != null) {
            if (this.verify) {
                byte[] b = getBytes(manEntry);
                man = new Manifest(new ByteArrayInputStream(b));
                if (!this.jvInitialized) {
                    this.jv = new JarVerifier(manEntry.getName(), b);
                }
            } else {
                man = new Manifest(super.getInputStream(manEntry));
            }
            this.manifest = man;
        }
        return man;
    }

    public JarEntry getJarEntry(String name) {
        return (JarEntry) getEntry(name);
    }

    @Override // java.util.zip.ZipFile
    public ZipEntry getEntry(String name) {
        ZipEntry ze = super.getEntry(name);
        if (ze != null) {
            return new JarFileEntry(ze);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public class JarEntryIterator implements Enumeration<JarEntry>, Iterator<JarEntry> {
        final Enumeration<? extends ZipEntry> e;

        private JarEntryIterator() {
            this.e = JarFile.super.entries();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.e.hasMoreElements();
        }

        @Override // java.util.Iterator
        public JarEntry next() {
            ZipEntry ze = this.e.nextElement();
            return new JarFileEntry(ze);
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return hasNext();
        }

        @Override // java.util.Enumeration
        public JarEntry nextElement() {
            return next();
        }
    }

    @Override // java.util.zip.ZipFile
    public Enumeration<JarEntry> entries() {
        return new JarEntryIterator();
    }

    @Override // java.util.zip.ZipFile
    public Stream<JarEntry> stream() {
        return StreamSupport.stream(Spliterators.spliterator(new JarEntryIterator(), size(), 1297), false);
    }

    public JarEntry entryFor(String name) {
        return new JarFileEntry(name);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public class JarFileEntry extends JarEntry {
        JarFileEntry(ZipEntry ze) {
            super(ze);
        }

        JarFileEntry(String name) {
            super(name);
        }

        @Override // java.util.jar.JarEntry
        public Attributes getAttributes() throws IOException {
            Manifest man = JarFile.this.getManifest();
            if (man != null) {
                return man.getAttributes(getName());
            }
            return null;
        }

        @Override // java.util.jar.JarEntry
        public Certificate[] getCertificates() {
            try {
                JarFile.this.maybeInstantiateVerifier();
                if (this.certs == null && JarFile.this.jv != null) {
                    this.certs = JarFile.this.jv.getCerts(JarFile.this, this);
                }
                if (this.certs == null) {
                    return null;
                }
                return (Certificate[]) this.certs.clone();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // java.util.jar.JarEntry
        public CodeSigner[] getCodeSigners() {
            try {
                JarFile.this.maybeInstantiateVerifier();
                if (this.signers == null && JarFile.this.jv != null) {
                    this.signers = JarFile.this.jv.getCodeSigners(JarFile.this, this);
                }
                if (this.signers == null) {
                    return null;
                }
                return (CodeSigner[]) this.signers.clone();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeInstantiateVerifier() throws IOException {
        if (this.jv == null && this.verify) {
            String name = getManifestName(true);
            if (name != null) {
                getManifest();
            } else {
                this.verify = false;
            }
        }
    }

    private void initializeVerifier() {
        byte[] b;
        ManifestEntryVerifier mev = null;
        try {
            List<String> names = getManifestAndSignatureRelatedFiles();
            for (String name : names) {
                JarEntry e = getJarEntry(name);
                if (e == null) {
                    throw new JarException("corrupted jar file");
                }
                if (mev == null) {
                    mev = new ManifestEntryVerifier(getManifestFromReference());
                }
                if (name.equalsIgnoreCase(MANIFEST_NAME)) {
                    b = this.jv.manifestRawBytes;
                } else {
                    byte[] b2 = getBytes(e);
                    b = b2;
                }
                if (b != null && b.length > 0) {
                    this.jv.beginEntry(e, mev);
                    this.jv.update(b.length, b, 0, b.length, mev);
                    this.jv.update(-1, null, 0, 0, mev);
                }
            }
        } catch (IOException | IllegalArgumentException ex) {
            this.jv = null;
            this.verify = false;
            if (JarVerifier.debug != null) {
                JarVerifier.debug.println("jarfile parsing error!");
                ex.printStackTrace();
            }
        }
        if (this.jv != null) {
            this.jv.doneWithMeta();
            if (JarVerifier.debug != null) {
                JarVerifier.debug.println("done with meta!");
            }
            if (this.jv.nothingToVerify()) {
                if (JarVerifier.debug != null) {
                    JarVerifier.debug.println("nothing to verify!");
                }
                this.jv = null;
                this.verify = false;
            }
        }
    }

    private byte[] getBytes(ZipEntry ze) throws IOException {
        InputStream is = super.getInputStream(ze);
        try {
            byte[] readFully = IOUtils.readFully(is, (int) ze.getSize(), true);
            if (is != null) {
                is.close();
            }
            return readFully;
        } catch (Throwable th) {
            if (is != null) {
                try {
                    is.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // java.util.zip.ZipFile
    public synchronized InputStream getInputStream(ZipEntry ze) throws IOException {
        maybeInstantiateVerifier();
        if (this.jv == null) {
            return super.getInputStream(ze);
        }
        if (!this.jvInitialized) {
            initializeVerifier();
            this.jvInitialized = true;
            if (this.jv == null) {
                return super.getInputStream(ze);
            }
        }
        return new JarVerifier.VerifierStream(getManifestFromReference(), ze instanceof JarFileEntry ? (JarEntry) ze : getJarEntry(ze.getName()), super.getInputStream(ze), this.jv);
    }

    static {
        CLASSPATH_LASTOCC[99] = 1;
        CLASSPATH_LASTOCC[108] = 2;
        CLASSPATH_LASTOCC[115] = 5;
        CLASSPATH_LASTOCC[45] = 6;
        CLASSPATH_LASTOCC[112] = 7;
        CLASSPATH_LASTOCC[97] = 8;
        CLASSPATH_LASTOCC[116] = 9;
        CLASSPATH_LASTOCC[104] = 10;
        for (int i = 0; i < 9; i++) {
            CLASSPATH_OPTOSFT[i] = 10;
        }
        CLASSPATH_OPTOSFT[9] = 1;
    }

    private synchronized JarEntry getManEntry() {
        String name;
        if (this.manEntry == null && (name = getManifestName(false)) != null) {
            this.manEntry = (JarEntry) super.getEntry(name);
        }
        return this.manEntry;
    }

    public boolean hasClassPathAttribute() throws IOException {
        checkForSpecialAttributes();
        return this.hasClassPathAttribute;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
    
        r2 = r2 + java.lang.Math.max((r3 + 1) - r10[r4 & 127], r11[r3]);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean match(char[] r8, byte[] r9, int[] r10, int[] r11) {
        /*
            r7 = this;
            int r0 = r8.length
            int r1 = r9.length
            int r1 = r1 - r0
            r2 = 0
        L4:
            if (r2 > r1) goto L34
            int r3 = r0 + (-1)
        L8:
            if (r3 < 0) goto L32
            int r4 = r2 + r3
            r4 = r9[r4]
            char r4 = (char) r4
            int r5 = r4 + (-65)
            int r6 = 90 - r4
            r5 = r5 | r6
            if (r5 < 0) goto L1a
            int r5 = r4 + 32
            char r5 = (char) r5
            goto L1b
        L1a:
            r5 = r4
        L1b:
            r4 = r5
            char r5 = r8[r3]
            if (r4 == r5) goto L2f
            int r5 = r3 + 1
            r6 = r4 & 127(0x7f, float:1.78E-43)
            r6 = r10[r6]
            int r5 = r5 - r6
            r6 = r11[r3]
            int r5 = java.lang.Math.max(r5, r6)
            int r2 = r2 + r5
            goto L4
        L2f:
            int r3 = r3 + (-1)
            goto L8
        L32:
            r3 = 1
            return r3
        L34:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.jar.JarFile.match(char[], byte[], int[], int[]):boolean");
    }

    private void checkForSpecialAttributes() throws IOException {
        if (this.hasCheckedSpecialAttributes) {
            return;
        }
        JarEntry manEntry = getManEntry();
        if (manEntry != null) {
            byte[] b = getBytes(manEntry);
            if (match(CLASSPATH_CHARS, b, CLASSPATH_LASTOCC, CLASSPATH_OPTOSFT)) {
                this.hasClassPathAttribute = true;
            }
        }
        this.hasCheckedSpecialAttributes = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public JarEntry newEntry(ZipEntry ze) {
        return new JarFileEntry(ze);
    }
}
