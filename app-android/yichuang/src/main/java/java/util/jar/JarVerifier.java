package java.util.jar;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.security.CodeSigner;
import java.security.CodeSource;
import java.security.NoSuchAlgorithmException;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.zip.ZipEntry;
import jdk.internal.util.jar.JarIndex;
import sun.security.util.Debug;
import sun.security.util.ManifestDigester;
import sun.security.util.ManifestEntryVerifier;
import sun.security.util.SignatureFileVerifier;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class JarVerifier {
    static final Debug debug = Debug.getInstance("jar");
    boolean eagerValidation;
    private List<CodeSigner[]> jarCodeSigners;
    private URL lastURL;
    private Map<CodeSigner[], CodeSource> lastURLMap;
    private volatile ManifestDigester manDig;
    final String manifestName;
    byte[] manifestRawBytes;
    private ArrayList<CodeSigner[]> signerCache;
    private Map<String, CodeSigner[]> signerMap;
    private boolean parsingBlockOrSF = false;
    private boolean parsingMeta = true;
    private boolean anyToVerify = true;
    private Object csdomain = new Object();
    private Map<URL, Map<CodeSigner[], CodeSource>> urlToCodeSourceMap = new HashMap();
    private Map<CodeSigner[], CodeSource> signerToCodeSource = new HashMap();
    private CodeSigner[] emptySigner = new CodeSigner[0];
    private Enumeration<String> emptyEnumeration = new Enumeration<String>() { // from class: java.util.jar.JarVerifier.3
        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return false;
        }

        @Override // java.util.Enumeration
        public String nextElement() {
            throw new NoSuchElementException();
        }
    };
    private Hashtable<String, CodeSigner[]> sigFileSigners = new Hashtable<>();
    private Hashtable<String, CodeSigner[]> verifiedSigners = new Hashtable<>();
    private Hashtable<String, byte[]> sigFileData = new Hashtable<>(11);
    private ArrayList<SignatureFileVerifier> pendingBlocks = new ArrayList<>();
    private ByteArrayOutputStream baos = new ByteArrayOutputStream();
    private List<Object> manifestDigests = new ArrayList();

    public JarVerifier(String name, byte[] rawBytes) {
        this.manifestRawBytes = null;
        this.manifestName = name;
        this.manifestRawBytes = rawBytes;
    }

    public void beginEntry(JarEntry je, ManifestEntryVerifier mev) throws IOException {
        if (je == null) {
            return;
        }
        if (debug != null) {
            debug.println("beginEntry " + je.getName());
        }
        String name = je.getName();
        if (this.parsingMeta) {
            String uname = name.toUpperCase(Locale.ENGLISH);
            if (uname.startsWith("META-INF/") || uname.startsWith("/META-INF/")) {
                if (je.isDirectory()) {
                    mev.setEntry(null, je);
                    return;
                }
                if (uname.equals(JarFile.MANIFEST_NAME) || uname.equals(JarIndex.INDEX_NAME)) {
                    return;
                }
                if (SignatureFileVerifier.isBlockOrSF(uname)) {
                    this.parsingBlockOrSF = true;
                    this.baos.reset();
                    mev.setEntry(null, je);
                    return;
                }
            }
        }
        if (this.parsingMeta) {
            doneWithMeta();
        }
        if (je.isDirectory()) {
            mev.setEntry(null, je);
            return;
        }
        if (name.startsWith("./")) {
            name = name.substring(2);
        }
        if (name.startsWith("/")) {
            name = name.substring(1);
        }
        if (this.sigFileSigners.get(name) != null || this.verifiedSigners.get(name) != null) {
            mev.setEntry(name, je);
        } else {
            mev.setEntry(null, je);
        }
    }

    public void update(int b, ManifestEntryVerifier mev) throws IOException {
        if (b != -1) {
            if (this.parsingBlockOrSF) {
                this.baos.write(b);
                return;
            } else {
                mev.update((byte) b);
                return;
            }
        }
        processEntry(mev);
    }

    public void update(int n, byte[] b, int off, int len, ManifestEntryVerifier mev) throws IOException {
        if (n != -1) {
            if (this.parsingBlockOrSF) {
                this.baos.write(b, off, n);
                return;
            } else {
                mev.update(b, off, n);
                return;
            }
        }
        processEntry(mev);
    }

    private void processEntry(ManifestEntryVerifier mev) throws IOException {
        if (!this.parsingBlockOrSF) {
            JarEntry je = mev.getEntry();
            if (je != null && je.signers == null) {
                je.signers = mev.verify(this.verifiedSigners, this.sigFileSigners);
                je.certs = mapSignersToCertArray(je.signers);
                return;
            }
            return;
        }
        try {
            this.parsingBlockOrSF = false;
            if (debug != null) {
                debug.println("processEntry: processing block");
            }
            String uname = mev.getEntry().getName().toUpperCase(Locale.ENGLISH);
            if (uname.endsWith(".SF")) {
                String key = uname.substring(0, uname.length() - 3);
                byte[] bytes = this.baos.toByteArray();
                this.sigFileData.put(key, bytes);
                Iterator<SignatureFileVerifier> it = this.pendingBlocks.iterator();
                while (it.hasNext()) {
                    SignatureFileVerifier sfv = it.next();
                    if (sfv.needSignatureFile(key)) {
                        if (debug != null) {
                            debug.println("processEntry: processing pending block");
                        }
                        sfv.setSignatureFile(bytes);
                        sfv.process(this.sigFileSigners, this.manifestDigests);
                    }
                }
                return;
            }
            String key2 = uname.substring(0, uname.lastIndexOf("."));
            if (this.signerCache == null) {
                this.signerCache = new ArrayList<>();
            }
            if (this.manDig == null) {
                synchronized (this.manifestRawBytes) {
                    if (this.manDig == null) {
                        this.manDig = new ManifestDigester(this.manifestRawBytes);
                        this.manifestRawBytes = null;
                    }
                }
            }
            SignatureFileVerifier sfv2 = new SignatureFileVerifier(this.signerCache, this.manDig, uname, this.baos.toByteArray());
            if (sfv2.needSignatureFileBytes()) {
                byte[] bytes2 = this.sigFileData.get(key2);
                if (bytes2 == null) {
                    if (debug != null) {
                        debug.println("adding pending block");
                    }
                    this.pendingBlocks.add(sfv2);
                    return;
                }
                sfv2.setSignatureFile(bytes2);
            }
            sfv2.process(this.sigFileSigners, this.manifestDigests);
        } catch (IOException ioe) {
            if (debug != null) {
                debug.println("processEntry caught: " + ((Object) ioe));
            }
        } catch (NoSuchAlgorithmException nsae) {
            if (debug != null) {
                debug.println("processEntry caught: " + ((Object) nsae));
            }
        } catch (SignatureException se) {
            if (debug != null) {
                debug.println("processEntry caught: " + ((Object) se));
            }
        } catch (CertificateException ce) {
            if (debug != null) {
                debug.println("processEntry caught: " + ((Object) ce));
            }
        }
    }

    @Deprecated
    public Certificate[] getCerts(String name) {
        return mapSignersToCertArray(getCodeSigners(name));
    }

    public Certificate[] getCerts(JarFile jar, JarEntry entry) {
        return mapSignersToCertArray(getCodeSigners(jar, entry));
    }

    public CodeSigner[] getCodeSigners(String name) {
        return this.verifiedSigners.get(name);
    }

    public CodeSigner[] getCodeSigners(JarFile jar, JarEntry entry) {
        String name = entry.getName();
        if (this.eagerValidation && this.sigFileSigners.get(name) != null) {
            try {
                InputStream s = jar.getInputStream(entry);
                byte[] buffer = new byte[1024];
                for (int n = buffer.length; n != -1; n = s.read(buffer, 0, buffer.length)) {
                }
                s.close();
            } catch (IOException e) {
            }
        }
        return getCodeSigners(name);
    }

    private static Certificate[] mapSignersToCertArray(CodeSigner[] signers) {
        if (signers != null) {
            ArrayList<Certificate> certChains = new ArrayList<>();
            for (CodeSigner codeSigner : signers) {
                certChains.addAll(codeSigner.getSignerCertPath().getCertificates());
            }
            return (Certificate[]) certChains.toArray(new Certificate[certChains.size()]);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean nothingToVerify() {
        return !this.anyToVerify;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void doneWithMeta() {
        this.parsingMeta = false;
        this.anyToVerify = !this.sigFileSigners.isEmpty();
        this.baos = null;
        this.sigFileData = null;
        this.pendingBlocks = null;
        this.signerCache = null;
        this.manDig = null;
        if (this.sigFileSigners.containsKey(JarFile.MANIFEST_NAME)) {
            CodeSigner[] codeSigners = this.sigFileSigners.remove(JarFile.MANIFEST_NAME);
            this.verifiedSigners.put(JarFile.MANIFEST_NAME, codeSigners);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class VerifierStream extends InputStream {
        private InputStream is;
        private JarVerifier jv;
        private ManifestEntryVerifier mev;
        private long numLeft;

        /* JADX INFO: Access modifiers changed from: package-private */
        public VerifierStream(Manifest man, JarEntry je, InputStream is, JarVerifier jv) throws IOException {
            if (is == null) {
                throw new NullPointerException("is == null");
            }
            this.is = is;
            this.jv = jv;
            this.mev = new ManifestEntryVerifier(man);
            this.jv.beginEntry(je, this.mev);
            this.numLeft = je.getSize();
            if (this.numLeft == 0) {
                this.jv.update(-1, this.mev);
            }
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.is == null) {
                throw new IOException("stream closed");
            }
            if (this.numLeft <= 0) {
                return -1;
            }
            int b = this.is.read();
            this.jv.update(b, this.mev);
            this.numLeft--;
            if (this.numLeft == 0) {
                this.jv.update(-1, this.mev);
            }
            return b;
        }

        @Override // java.io.InputStream
        public int read(byte[] b, int off, int len) throws IOException {
            if (this.is == null) {
                throw new IOException("stream closed");
            }
            if (this.numLeft > 0 && this.numLeft < len) {
                len = (int) this.numLeft;
            }
            if (this.numLeft > 0) {
                int n = this.is.read(b, off, len);
                this.jv.update(n, b, off, len, this.mev);
                this.numLeft -= n;
                if (this.numLeft == 0) {
                    this.jv.update(-1, b, off, len, this.mev);
                }
                return n;
            }
            return -1;
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.is != null) {
                this.is.close();
            }
            this.is = null;
            this.mev = null;
            this.jv = null;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            if (this.is == null) {
                throw new IOException("stream closed");
            }
            return this.is.available();
        }
    }

    private synchronized CodeSource mapSignersToCodeSource(URL url, CodeSigner[] signers) {
        Map<CodeSigner[], CodeSource> map;
        CodeSource cs;
        if (url == this.lastURL) {
            map = this.lastURLMap;
        } else {
            map = this.urlToCodeSourceMap.get(url);
            if (map == null) {
                map = new HashMap();
                this.urlToCodeSourceMap.put(url, map);
            }
            this.lastURLMap = map;
            this.lastURL = url;
        }
        cs = map.get(signers);
        if (cs == null) {
            cs = new VerifierCodeSource(this.csdomain, url, signers);
            this.signerToCodeSource.put(signers, cs);
        }
        return cs;
    }

    private CodeSource[] mapSignersToCodeSources(URL url, List<CodeSigner[]> signers, boolean unsigned) {
        List<CodeSource> sources = new ArrayList<>();
        for (int i = 0; i < signers.size(); i++) {
            sources.add(mapSignersToCodeSource(url, signers.get(i)));
        }
        if (unsigned) {
            sources.add(mapSignersToCodeSource(url, null));
        }
        return (CodeSource[]) sources.toArray(new CodeSource[sources.size()]);
    }

    private CodeSigner[] findMatchingSigners(CodeSource cs) {
        if (cs instanceof VerifierCodeSource) {
            VerifierCodeSource vcs = (VerifierCodeSource) cs;
            if (vcs.isSameDomain(this.csdomain)) {
                return ((VerifierCodeSource) cs).getPrivateSigners();
            }
        }
        CodeSource[] sources = mapSignersToCodeSources(cs.getLocation(), getJarCodeSigners(), true);
        List<CodeSource> sourceList = new ArrayList<>();
        for (CodeSource codeSource : sources) {
            sourceList.add(codeSource);
        }
        int j = sourceList.indexOf(cs);
        if (j != -1) {
            CodeSigner[] match = ((VerifierCodeSource) sourceList.get(j)).getPrivateSigners();
            if (match == null) {
                return this.emptySigner;
            }
            return match;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class VerifierCodeSource extends CodeSource {
        private static final long serialVersionUID = -9047366145967768825L;
        Object csdomain;
        Certificate[] vcerts;
        URL vlocation;
        CodeSigner[] vsigners;

        VerifierCodeSource(Object csdomain, URL location, CodeSigner[] signers) {
            super(location, signers);
            this.csdomain = csdomain;
            this.vlocation = location;
            this.vsigners = signers;
        }

        VerifierCodeSource(Object csdomain, URL location, Certificate[] certs) {
            super(location, certs);
            this.csdomain = csdomain;
            this.vlocation = location;
            this.vcerts = certs;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof VerifierCodeSource) {
                VerifierCodeSource that = (VerifierCodeSource) obj;
                if (isSameDomain(that.csdomain)) {
                    if (that.vsigners != this.vsigners || that.vcerts != this.vcerts) {
                        return false;
                    }
                    if (that.vlocation != null) {
                        return that.vlocation.equals(this.vlocation);
                    }
                    if (this.vlocation == null) {
                        return true;
                    }
                    return this.vlocation.equals(that.vlocation);
                }
            }
            return super.equals(obj);
        }

        boolean isSameDomain(Object csdomain) {
            return this.csdomain == csdomain;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public CodeSigner[] getPrivateSigners() {
            return this.vsigners;
        }

        private Certificate[] getPrivateCertificates() {
            return this.vcerts;
        }
    }

    private synchronized Map<String, CodeSigner[]> signerMap() {
        if (this.signerMap == null) {
            this.signerMap = new HashMap(this.verifiedSigners.size() + this.sigFileSigners.size());
            this.signerMap.putAll(this.verifiedSigners);
            this.signerMap.putAll(this.sigFileSigners);
        }
        return this.signerMap;
    }

    public synchronized Enumeration<String> entryNames(JarFile jar, CodeSource[] cs) {
        final Iterator<Map.Entry<String, CodeSigner[]>> itor;
        final List<CodeSigner[]> req;
        final Enumeration<String> enum2;
        Map<String, CodeSigner[]> map = signerMap();
        itor = map.entrySet().iterator();
        boolean matchUnsigned = false;
        req = new ArrayList<>(cs.length);
        for (CodeSource codeSource : cs) {
            CodeSigner[] match = findMatchingSigners(codeSource);
            if (match != null) {
                if (match.length > 0) {
                    req.add(match);
                } else {
                    matchUnsigned = true;
                }
            } else {
                matchUnsigned = true;
            }
        }
        enum2 = matchUnsigned ? unsignedEntryNames(jar) : this.emptyEnumeration;
        return new Enumeration<String>() { // from class: java.util.jar.JarVerifier.1
            String name;

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                if (this.name != null) {
                    return true;
                }
                while (itor.hasNext()) {
                    Map.Entry<String, CodeSigner[]> e = (Map.Entry) itor.next();
                    if (req.contains(e.getValue())) {
                        this.name = e.getKey();
                        return true;
                    }
                }
                if (enum2.hasMoreElements()) {
                    this.name = (String) enum2.nextElement();
                    return true;
                }
                return false;
            }

            @Override // java.util.Enumeration
            public String nextElement() {
                if (hasMoreElements()) {
                    String value = this.name;
                    this.name = null;
                    return value;
                }
                throw new NoSuchElementException();
            }
        };
    }

    public Enumeration<JarEntry> entries2(final JarFile jar, final Enumeration<? extends ZipEntry> e) {
        final Map<String, CodeSigner[]> map = new HashMap<>();
        map.putAll(signerMap());
        return new Enumeration<JarEntry>() { // from class: java.util.jar.JarVerifier.2
            JarEntry entry;
            Enumeration<String> signers = null;

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                if (this.entry != null) {
                    return true;
                }
                while (e.hasMoreElements()) {
                    ZipEntry ze = (ZipEntry) e.nextElement();
                    if (!JarVerifier.isSigningRelated(ze.getName())) {
                        this.entry = jar.newEntry(ze);
                        return true;
                    }
                }
                if (this.signers == null) {
                    this.signers = Collections.enumeration(map.keySet());
                }
                if (this.signers.hasMoreElements()) {
                    String name = this.signers.nextElement();
                    this.entry = jar.newEntry(new ZipEntry(name));
                    return true;
                }
                return false;
            }

            @Override // java.util.Enumeration
            public JarEntry nextElement() {
                if (hasMoreElements()) {
                    JarEntry je = this.entry;
                    map.remove(je.getName());
                    this.entry = null;
                    return je;
                }
                throw new NoSuchElementException();
            }
        };
    }

    static boolean isSigningRelated(String name) {
        return SignatureFileVerifier.isSigningRelated(name);
    }

    private Enumeration<String> unsignedEntryNames(JarFile jar) {
        final Map<String, CodeSigner[]> map = signerMap();
        final Enumeration<JarEntry> entries = jar.entries();
        return new Enumeration<String>() { // from class: java.util.jar.JarVerifier.4
            String name;

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                if (this.name != null) {
                    return true;
                }
                while (entries.hasMoreElements()) {
                    ZipEntry e = (ZipEntry) entries.nextElement();
                    String value = e.getName();
                    if (!e.isDirectory() && !JarVerifier.isSigningRelated(value) && map.get(value) == null) {
                        this.name = value;
                        return true;
                    }
                }
                return false;
            }

            @Override // java.util.Enumeration
            public String nextElement() {
                if (hasMoreElements()) {
                    String value = this.name;
                    this.name = null;
                    return value;
                }
                throw new NoSuchElementException();
            }
        };
    }

    private synchronized List<CodeSigner[]> getJarCodeSigners() {
        if (this.jarCodeSigners == null) {
            HashSet<CodeSigner[]> set = new HashSet<>();
            set.addAll(signerMap().values());
            this.jarCodeSigners = new ArrayList();
            this.jarCodeSigners.addAll(set);
        }
        return this.jarCodeSigners;
    }

    public synchronized CodeSource[] getCodeSources(JarFile jar, URL url) {
        boolean hasUnsigned;
        hasUnsigned = unsignedEntryNames(jar).hasMoreElements();
        return mapSignersToCodeSources(url, getJarCodeSigners(), hasUnsigned);
    }

    public CodeSource getCodeSource(URL url, String name) {
        CodeSigner[] signers = signerMap().get(name);
        return mapSignersToCodeSource(url, signers);
    }

    public CodeSource getCodeSource(URL url, JarFile jar, JarEntry je) {
        return mapSignersToCodeSource(url, getCodeSigners(jar, je));
    }

    public void setEagerValidation(boolean eager) {
        this.eagerValidation = eager;
    }

    public synchronized List<Object> getManifestDigests() {
        return Collections.unmodifiableList(this.manifestDigests);
    }

    static CodeSource getUnsignedCS(URL url) {
        return new VerifierCodeSource((Object) null, url, (Certificate[]) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isTrustedManifestEntry(String name) {
        CodeSigner[] forMan = this.verifiedSigners.get(this.manifestName);
        if (forMan == null) {
            return true;
        }
        CodeSigner[] forName = this.sigFileSigners.get(name);
        if (forName == null) {
            forName = this.verifiedSigners.get(name);
        }
        return forName != null && forName.length == forMan.length;
    }
}
