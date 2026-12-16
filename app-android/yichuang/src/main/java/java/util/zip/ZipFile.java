package java.util.zip;

import dalvik.system.CloseGuard;
import dalvik.system.ZipPathValidator;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.io.UncheckedIOException;
import java.lang.ref.Cleaner;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.LinkOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.Spliterators;
import java.util.TreeSet;
import java.util.WeakHashMap;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import jdk.internal.ref.CleanerFactory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ZipFile implements ZipConstants, Closeable {
    private static final int DEFLATED = 8;
    public static final int OPEN_DELETE = 4;
    public static final int OPEN_READ = 1;
    private static final int STORED = 0;
    private volatile boolean closeRequested;
    private final CloseGuard guard;
    private String lastEntryName;
    private int lastEntryPos;
    private final String name;
    private final CleanableResource res;

    public ZipFile(String name) throws IOException {
        this(new File(name), 1);
    }

    public ZipFile(File file, int mode) throws IOException {
        this(file, mode, StandardCharsets.UTF_8);
    }

    public ZipFile(File file) throws ZipException, IOException {
        this(file, 1);
    }

    public ZipFile(File file, int mode, Charset charset) throws IOException {
        this(file, mode, charset, true);
    }

    public ZipFile(File file, int mode, boolean enableZipPathValidator) throws IOException {
        this(file, mode, StandardCharsets.UTF_8, enableZipPathValidator);
    }

    public ZipFile(File file, int mode, Charset charset, boolean enableZipPathValidator) throws IOException {
        this.guard = CloseGuard.get();
        if ((mode & 1) == 0 || (mode & (-6)) != 0) {
            throw new IllegalArgumentException("Illegal mode: 0x" + Integer.toHexString(mode));
        }
        String name = file.getPath();
        File file2 = new File(name);
        Objects.requireNonNull(charset, "charset");
        this.name = name;
        boolean isZipPathValidatorEnabled = enableZipPathValidator && !ZipPathValidator.isClear();
        this.res = new CleanableResource(this, ZipCoder.get(charset), file2, mode, isZipPathValidatorEnabled);
    }

    public ZipFile(String name, Charset charset) throws IOException {
        this(new File(name), 1, charset);
    }

    public ZipFile(File file, Charset charset) throws IOException {
        this(file, 1, charset);
    }

    public String getComment() {
        synchronized (this) {
            ensureOpen();
            if (this.res.zsrc.comment == null) {
                return null;
            }
            return this.res.zsrc.zc.toString(this.res.zsrc.comment);
        }
    }

    public ZipEntry getEntry(String name) {
        Objects.requireNonNull(name, "name");
        ZipEntry entry = null;
        synchronized (this) {
            ensureOpen();
            int pos = this.res.zsrc.getEntryPos(name, true);
            if (pos != -1) {
                entry = getZipEntry(name, pos);
            }
        }
        return entry;
    }

    public InputStream getInputStream(ZipEntry entry) throws IOException {
        int pos;
        Objects.requireNonNull(entry, "entry");
        Source zsrc = this.res.zsrc;
        Set<InputStream> istreams = this.res.istreams;
        synchronized (this) {
            ensureOpen();
            if (Objects.equals(this.lastEntryName, entry.name)) {
                pos = this.lastEntryPos;
            } else {
                pos = zsrc.getEntryPos(entry.name, false);
            }
            if (pos == -1) {
                return null;
            }
            ZipFileInputStream in = new ZipFileInputStream(zsrc.cen, pos);
            switch (ZipUtils.CENHOW(zsrc.cen, pos)) {
                case 0:
                    synchronized (istreams) {
                        istreams.add(in);
                    }
                    return in;
                case 8:
                    long size = ZipUtils.CENLEN(zsrc.cen, pos) + 2;
                    if (size > 65536) {
                        size = 65536;
                    }
                    if (size <= 0) {
                        size = 4096;
                    }
                    InputStream is = new ZipFileInflaterInputStream(this, in, this.res, (int) size);
                    synchronized (istreams) {
                        istreams.add(is);
                    }
                    return is;
                default:
                    throw new ZipException("invalid compression method");
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private static class InflaterCleanupAction implements Runnable {
        private final Inflater inf;
        private final CleanableResource res;

        InflaterCleanupAction(Inflater inf, CleanableResource res) {
            this.inf = inf;
            this.res = res;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.res.releaseInflater(this.inf);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public class ZipFileInflaterInputStream extends InflaterInputStream {
        private final Cleaner.Cleanable cleanable;
        private volatile boolean closeRequested;
        private boolean eof;

        ZipFileInflaterInputStream(ZipFile zipFile, ZipFileInputStream zfin, CleanableResource res, int size) {
            this(zfin, res, res.getInflater(), size);
        }

        private ZipFileInflaterInputStream(ZipFileInputStream zfin, CleanableResource res, Inflater inf, int size) {
            super(zfin, inf, size, false);
            this.eof = false;
            this.cleanable = CleanerFactory.cleaner().register(this, new InflaterCleanupAction(inf, res));
        }

        @Override // java.util.zip.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.closeRequested) {
                return;
            }
            this.closeRequested = true;
            super.close();
            synchronized (ZipFile.this.res.istreams) {
                ZipFile.this.res.istreams.remove(this);
            }
            this.cleanable.clean();
        }

        @Override // java.util.zip.InflaterInputStream
        protected void fill() throws IOException {
            if (this.eof) {
                throw new EOFException("Unexpected end of ZLIB input stream");
            }
            this.len = this.in.read(this.buf, 0, this.buf.length);
            if (this.len == -1) {
                this.buf[0] = 0;
                this.len = 1;
                this.eof = true;
            }
            this.inf.setInput(this.buf, 0, this.len);
        }

        @Override // java.util.zip.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream
        public int available() throws IOException {
            if (this.closeRequested) {
                return 0;
            }
            long avail = ((ZipFileInputStream) this.in).size() - this.inf.getBytesWritten();
            if (avail > ZipUtils.UPPER_UNIXTIME_BOUND) {
                return Integer.MAX_VALUE;
            }
            return (int) avail;
        }
    }

    public String getName() {
        return this.name;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public class ZipEntryIterator<T extends ZipEntry> implements Enumeration<T>, Iterator<T> {
        private final int entryCount;
        private int i = 0;

        public ZipEntryIterator(int entryCount) {
            this.entryCount = entryCount;
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return hasNext();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            boolean z;
            synchronized (ZipFile.this) {
                ZipFile.this.ensureOpen();
                z = this.i < this.entryCount;
            }
            return z;
        }

        @Override // java.util.Enumeration
        public T nextElement() {
            return next();
        }

        @Override // java.util.Iterator
        public T next() {
            T t;
            synchronized (ZipFile.this) {
                ZipFile.this.ensureOpen();
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                ZipFile zipFile = ZipFile.this;
                Source source = ZipFile.this.res.zsrc;
                int i = this.i;
                this.i = i + 1;
                t = (T) zipFile.getZipEntry(null, source.getEntryPos(i * 3));
            }
            return t;
        }

        @Override // java.util.Enumeration
        public Iterator<T> asIterator() {
            return this;
        }
    }

    public Enumeration<? extends ZipEntry> entries() {
        ZipEntryIterator zipEntryIterator;
        synchronized (this) {
            ensureOpen();
            zipEntryIterator = new ZipEntryIterator(this.res.zsrc.total);
        }
        return zipEntryIterator;
    }

    private Enumeration<JarEntry> jarEntries() {
        ZipEntryIterator zipEntryIterator;
        synchronized (this) {
            ensureOpen();
            zipEntryIterator = new ZipEntryIterator(this.res.zsrc.total);
        }
        return zipEntryIterator;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private class EntrySpliterator<T> extends Spliterators.AbstractSpliterator<T> {
        private final int fence;
        private final IntFunction<T> gen;
        private int index;

        EntrySpliterator(int index, int fence, IntFunction<T> gen) {
            super(fence, 1297);
            this.index = index;
            this.fence = fence;
            this.gen = gen;
        }

        @Override // java.util.Spliterator
        public boolean tryAdvance(Consumer<? super T> consumer) {
            if (consumer == null) {
                throw new NullPointerException();
            }
            if (this.index >= 0 && this.index < this.fence) {
                synchronized (ZipFile.this) {
                    ZipFile.this.ensureOpen();
                    IntFunction<T> intFunction = this.gen;
                    Source source = ZipFile.this.res.zsrc;
                    int i = this.index;
                    this.index = i + 1;
                    consumer.accept(intFunction.apply(source.getEntryPos(i * 3)));
                }
                return true;
            }
            return false;
        }
    }

    public Stream<? extends ZipEntry> stream() {
        Stream<? extends ZipEntry> stream;
        synchronized (this) {
            ensureOpen();
            stream = StreamSupport.stream(new EntrySpliterator(0, this.res.zsrc.total, new IntFunction() { // from class: java.util.zip.ZipFile$$ExternalSyntheticLambda0
                @Override // java.util.function.IntFunction
                public final Object apply(int i) {
                    ZipEntry lambda$stream$0;
                    lambda$stream$0 = ZipFile.this.lambda$stream$0(i);
                    return lambda$stream$0;
                }
            }), false);
        }
        return stream;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ZipEntry lambda$stream$0(int pos) {
        return getZipEntry(null, pos);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getEntryName(int pos) {
        byte[] cen = this.res.zsrc.cen;
        int nlen = ZipUtils.CENNAM(cen, pos);
        ZipCoder zc = this.res.zsrc.zipCoderForPos(pos);
        return zc.toString(cen, pos + 46, nlen);
    }

    private Stream<String> entryNameStream() {
        Stream<String> stream;
        synchronized (this) {
            ensureOpen();
            stream = StreamSupport.stream(new EntrySpliterator(0, this.res.zsrc.total, new IntFunction() { // from class: java.util.zip.ZipFile$$ExternalSyntheticLambda2
                @Override // java.util.function.IntFunction
                public final Object apply(int i) {
                    String entryName;
                    entryName = ZipFile.this.getEntryName(i);
                    return entryName;
                }
            }), false);
        }
        return stream;
    }

    private Stream<JarEntry> jarStream() {
        Stream<JarEntry> stream;
        synchronized (this) {
            ensureOpen();
            stream = StreamSupport.stream(new EntrySpliterator(0, this.res.zsrc.total, new IntFunction() { // from class: java.util.zip.ZipFile$$ExternalSyntheticLambda1
                @Override // java.util.function.IntFunction
                public final Object apply(int i) {
                    JarEntry lambda$jarStream$1;
                    lambda$jarStream$1 = ZipFile.this.lambda$jarStream$1(i);
                    return lambda$jarStream$1;
                }
            }), false);
        }
        return stream;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ JarEntry lambda$jarStream$1(int pos) {
        return (JarEntry) getZipEntry(null, pos);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ZipEntry getZipEntry(String name, int pos) {
        ZipEntry e;
        byte[] cen = this.res.zsrc.cen;
        int nlen = ZipUtils.CENNAM(cen, pos);
        int elen = ZipUtils.CENEXT(cen, pos);
        int clen = ZipUtils.CENCOM(cen, pos);
        ZipCoder zc = this.res.zsrc.zipCoderForPos(pos);
        if (name != null) {
            if (nlen > 0 && !name.isEmpty() && zc.hasTrailingSlash(cen, pos + 46 + nlen) && !name.endsWith("/")) {
                name = name + '/';
            }
        } else {
            name = zc.toString(cen, pos + 46, nlen);
        }
        if (this instanceof JarFile) {
            e = ((JarFile) this).entryFor(name);
        } else {
            e = new ZipEntry(name);
        }
        e.flag = ZipUtils.CENFLG(cen, pos);
        e.xdostime = ZipUtils.CENTIM(cen, pos);
        e.crc = ZipUtils.CENCRC(cen, pos);
        e.size = ZipUtils.CENLEN(cen, pos);
        e.csize = ZipUtils.CENSIZ(cen, pos);
        e.method = ZipUtils.CENHOW(cen, pos);
        if (ZipUtils.CENVEM_FA(cen, pos) == 3) {
            e.extraAttributes = ZipUtils.CENATX_PERMS(cen, pos) & 65535;
        }
        if (elen != 0) {
            int start = pos + 46 + nlen;
            e.setExtra0(Arrays.copyOfRange(cen, start, start + elen), true, false);
        }
        if (clen != 0) {
            e.comment = zc.toString(cen, pos + 46 + nlen + elen, clen);
        }
        this.lastEntryName = e.name;
        this.lastEntryPos = pos;
        return e;
    }

    public int size() {
        int i;
        synchronized (this) {
            ensureOpen();
            i = this.res.zsrc.total;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class CleanableResource implements Runnable {
        final Cleaner.Cleanable cleanable;
        Deque<Inflater> inflaterCache;
        final Set<InputStream> istreams;
        Source zsrc;

        CleanableResource(ZipFile zf, ZipCoder zc, File file, int mode) throws IOException {
            this(zf, zc, file, mode, false);
        }

        CleanableResource(ZipFile zf, ZipCoder zc, File file, int mode, boolean enableZipPathValidator) throws IOException {
            this.cleanable = CleanerFactory.cleaner().register(zf, this);
            this.istreams = Collections.newSetFromMap(new WeakHashMap());
            this.inflaterCache = new ArrayDeque();
            this.zsrc = Source.get(file, (mode & 4) != 0, zc, enableZipPathValidator);
        }

        void clean() {
            this.cleanable.clean();
        }

        Inflater getInflater() {
            synchronized (this.inflaterCache) {
                Inflater inf = this.inflaterCache.poll();
                return inf != null ? inf : new Inflater(true);
            }
        }

        void releaseInflater(Inflater inf) {
            Deque<Inflater> inflaters = this.inflaterCache;
            if (inflaters != null) {
                synchronized (inflaters) {
                    if (inflaters == this.inflaterCache) {
                        inf.reset();
                        inflaters.add(inf);
                        return;
                    }
                }
            }
            inf.end();
        }

        @Override // java.lang.Runnable
        public void run() {
            IOException ioe = null;
            Deque<Inflater> inflaters = this.inflaterCache;
            if (inflaters != null) {
                synchronized (inflaters) {
                    while (true) {
                        Inflater inf = inflaters.poll();
                        if (inf == null) {
                            break;
                        } else {
                            inf.end();
                        }
                    }
                    this.inflaterCache = null;
                }
            }
            if (this.istreams != null) {
                synchronized (this.istreams) {
                    if (!this.istreams.isEmpty()) {
                        InputStream[] copy = (InputStream[]) this.istreams.toArray(new InputStream[0]);
                        this.istreams.clear();
                        for (InputStream is : copy) {
                            try {
                                is.close();
                            } catch (IOException e) {
                                if (ioe == null) {
                                    ioe = e;
                                } else {
                                    ioe.addSuppressed(e);
                                }
                            }
                        }
                    }
                }
            }
            if (this.zsrc != null) {
                synchronized (this.zsrc) {
                    try {
                        Source.release(this.zsrc);
                        this.zsrc = null;
                    } catch (IOException e2) {
                        if (ioe == null) {
                            ioe = e2;
                        } else {
                            ioe.addSuppressed(e2);
                        }
                    }
                }
            }
            if (ioe != null) {
                throw new UncheckedIOException(ioe);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closeRequested) {
            return;
        }
        if (this.guard != null) {
            this.guard.close();
        }
        this.closeRequested = true;
        synchronized (this) {
            try {
                try {
                    this.res.clean();
                } catch (UncheckedIOException ioe) {
                    throw ioe.getCause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ensureOpen() {
        if (this.closeRequested) {
            throw new IllegalStateException("zip file closed");
        }
        if (this.res.zsrc == null) {
            throw new IllegalStateException("The object is not initialized.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ensureOpenOrZipException() throws IOException {
        if (this.closeRequested) {
            throw new ZipException("ZipFile closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public class ZipFileInputStream extends InputStream {
        private volatile boolean closeRequested;
        private long pos;
        protected long rem;
        protected long size;
        private long startingPos;

        ZipFileInputStream(byte[] cen, int cenpos) {
            this.rem = ZipUtils.CENSIZ(cen, cenpos);
            this.size = ZipUtils.CENLEN(cen, cenpos);
            this.pos = ZipUtils.CENOFF(cen, cenpos);
            if (this.rem == 4294967295L || this.size == 4294967295L || this.pos == 4294967295L) {
                checkZIP64(cen, cenpos);
            }
            this.pos = -(this.pos + ZipFile.this.res.zsrc.locpos);
        }

        private void checkZIP64(byte[] cen, int cenpos) {
            int off = cenpos + 46 + ZipUtils.CENNAM(cen, cenpos);
            int end = ZipUtils.CENEXT(cen, cenpos) + off;
            while (off + 4 < end) {
                int tag = ZipUtils.get16(cen, off);
                int sz = ZipUtils.get16(cen, off + 2);
                int off2 = off + 4;
                if (off2 + sz <= end) {
                    if (tag == 1) {
                        if (this.size == 4294967295L) {
                            if (sz >= 8 && off2 + 8 <= end) {
                                this.size = ZipUtils.get64(cen, off2);
                                sz -= 8;
                                off2 += 8;
                            } else {
                                return;
                            }
                        }
                        if (this.rem == 4294967295L) {
                            if (sz >= 8 && off2 + 8 <= end) {
                                this.rem = ZipUtils.get64(cen, off2);
                                sz -= 8;
                                off2 += 8;
                            } else {
                                return;
                            }
                        }
                        if (this.pos == 4294967295L && sz >= 8 && off2 + 8 <= end) {
                            this.pos = ZipUtils.get64(cen, off2);
                            int i = sz - 8;
                            int i2 = off2 + 8;
                            return;
                        }
                        return;
                    }
                    off = off2 + sz;
                } else {
                    return;
                }
            }
        }

        private long initDataOffset() throws IOException {
            if (this.pos <= 0) {
                byte[] loc = new byte[30];
                this.pos = -this.pos;
                int len = ZipFile.this.res.zsrc.readFullyAt(loc, 0, loc.length, this.pos);
                if (len != 30) {
                    throw new ZipException("ZipFile error reading zip file");
                }
                if (ZipUtils.LOCSIG(loc) == ZipConstants.LOCSIG) {
                    this.pos += ZipUtils.LOCNAM(loc) + 30 + ZipUtils.LOCEXT(loc);
                    this.startingPos = this.pos;
                } else {
                    throw new ZipException("ZipFile invalid LOC header (bad signature)");
                }
            }
            return this.pos;
        }

        @Override // java.io.InputStream
        public int read(byte[] b, int off, int len) throws IOException {
            synchronized (ZipFile.this) {
                ZipFile.this.ensureOpenOrZipException();
                initDataOffset();
                if (this.rem == 0) {
                    return -1;
                }
                if (len > this.rem) {
                    len = (int) this.rem;
                }
                if (len <= 0) {
                    return 0;
                }
                int len2 = ZipFile.this.res.zsrc.readAt(b, off, len, this.pos);
                if (len2 > 0) {
                    this.pos += len2;
                    this.rem -= len2;
                }
                if (this.rem == 0) {
                    close();
                }
                return len2;
            }
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            byte[] b = new byte[1];
            if (read(b, 0, 1) == 1) {
                return b[0] & Character.DIRECTIONALITY_UNDEFINED;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public long skip(long n) throws IOException {
            synchronized (ZipFile.this) {
                initDataOffset();
                long newPos = this.pos + n;
                if (n > 0) {
                    if (newPos < 0 || n > this.rem) {
                        n = this.rem;
                    }
                } else if (newPos < this.startingPos) {
                    n = this.startingPos - this.pos;
                }
                this.pos += n;
                this.rem -= n;
            }
            if (this.rem == 0) {
                close();
            }
            return n;
        }

        @Override // java.io.InputStream
        public int available() {
            if (this.rem > ZipUtils.UPPER_UNIXTIME_BOUND) {
                return Integer.MAX_VALUE;
            }
            return (int) this.rem;
        }

        public long size() {
            return this.size;
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.closeRequested) {
                return;
            }
            this.closeRequested = true;
            this.rem = 0L;
            synchronized (ZipFile.this.res.istreams) {
                ZipFile.this.res.istreams.remove(this);
            }
        }
    }

    public boolean startsWithLocHeader() {
        return this.res.zsrc.startsWithLoc;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List<String> getManifestAndSignatureRelatedFiles() {
        List<String> of;
        synchronized (this) {
            ensureOpen();
            Source zsrc = this.res.zsrc;
            int[] metanames = zsrc.signatureMetaNames;
            List<String> files = null;
            if (zsrc.manifestPos >= 0) {
                files = new ArrayList<>();
                files.add(getEntryName(zsrc.manifestPos));
            }
            if (metanames != null) {
                if (files == null) {
                    files = new ArrayList<>();
                }
                for (int i : metanames) {
                    files.add(getEntryName(i));
                }
            }
            of = files == null ? List.of() : files;
        }
        return of;
    }

    private int getManifestNum() {
        int i;
        synchronized (this) {
            ensureOpen();
            i = this.res.zsrc.manifestNum;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String getManifestName(boolean onlyIfSignatureRelatedFiles) {
        synchronized (this) {
            ensureOpen();
            Source zsrc = this.res.zsrc;
            int pos = zsrc.manifestPos;
            if (pos >= 0 && (!onlyIfSignatureRelatedFiles || zsrc.signatureMetaNames != null)) {
                return getEntryName(pos);
            }
            return null;
        }
    }

    private int[] getMetaInfVersions() {
        int[] iArr;
        synchronized (this) {
            ensureOpen();
            iArr = this.res.zsrc.metaVersions;
        }
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class Source {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static final int BUF_SIZE = 8192;
        private static final int META_INF_LEN = 9;
        private static final int ZIP_ENDCHAIN = -1;
        private byte[] cen;
        private byte[] comment;
        private int[] entries;
        private final Key key;
        private long locpos;
        private int[] metaVersions;
        private int[] signatureMetaNames;
        private final boolean startsWithLoc;
        private int[] table;
        private int tablelen;
        private int total;
        private final ZipCoder zc;
        private RandomAccessFile zfile;
        private static final int[] EMPTY_META_VERSIONS = new int[0];
        private static final HashMap<Key, Source> files = new HashMap<>();
        private int refs = 1;
        private int manifestPos = -1;
        private int manifestNum = 0;

        private int checkAndAddEntry(int pos, int index) throws ZipException {
            byte[] cen = this.cen;
            if (ZipUtils.CENSIG(cen, pos) != ZipConstants.CENSIG) {
                zerror("invalid CEN header (bad signature)");
            }
            int method = ZipUtils.CENHOW(cen, pos);
            int flag = ZipUtils.CENFLG(cen, pos);
            if ((flag & 1) != 0) {
                zerror("invalid CEN header (encrypted entry)");
            }
            if (method != 0 && method != 8) {
                zerror("invalid CEN header (bad compression method: " + method + ")");
            }
            int entryPos = pos + 46;
            int nlen = ZipUtils.CENNAM(cen, pos);
            if (entryPos + nlen > cen.length - 22) {
                zerror("invalid CEN header (bad header size)");
            }
            try {
                ZipCoder zcp = zipCoderForPos(pos);
                int hash = zcp.checkedHash(cen, entryPos, nlen);
                int hsh = (Integer.MAX_VALUE & hash) % this.tablelen;
                int next = this.table[hsh];
                this.table[hsh] = index;
                int index2 = index + 1;
                try {
                    this.entries[index] = hash;
                    int index3 = index2 + 1;
                    try {
                        this.entries[index2] = next;
                        this.entries[index3] = pos;
                    } catch (Exception e) {
                        zerror("invalid CEN header (bad entry name)");
                        return nlen;
                    }
                } catch (Exception e2) {
                }
            } catch (Exception e3) {
            }
            return nlen;
        }

        private int getEntryHash(int index) {
            return this.entries[index];
        }

        private int getEntryNext(int index) {
            return this.entries[index + 1];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int getEntryPos(int index) {
            return this.entries[index + 2];
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        public static class Key {
            final BasicFileAttributes attrs;
            File file;
            final boolean isZipFilePathValidatorEnabled;
            final boolean utf8;

            public Key(File file, BasicFileAttributes attrs, ZipCoder zc) {
                this(file, attrs, zc, Source.$assertionsDisabled);
            }

            public Key(File file, BasicFileAttributes attrs, ZipCoder zc, boolean isZipFilePathValidatorEnabled) {
                this.attrs = attrs;
                this.file = file;
                this.utf8 = zc.isUTF8();
                this.isZipFilePathValidatorEnabled = isZipFilePathValidatorEnabled;
            }

            public int hashCode() {
                long t = (this.utf8 ? 0L : Long.MAX_VALUE) + this.attrs.lastModifiedTime().toMillis();
                return ((int) ((t >>> 32) ^ t)) + this.file.hashCode() + Boolean.hashCode(this.isZipFilePathValidatorEnabled);
            }

            public boolean equals(Object obj) {
                if (!(obj instanceof Key)) {
                    return Source.$assertionsDisabled;
                }
                Key key = (Key) obj;
                if (key.utf8 != this.utf8 || !this.attrs.lastModifiedTime().equals(key.attrs.lastModifiedTime()) || key.isZipFilePathValidatorEnabled != this.isZipFilePathValidatorEnabled) {
                    return Source.$assertionsDisabled;
                }
                Object fk = this.attrs.fileKey();
                if (fk != null) {
                    return fk.equals(key.attrs.fileKey());
                }
                return this.file.equals(key.file);
            }
        }

        static Source get(File file, boolean toDelete, ZipCoder zc, boolean isZipPathValidatorEnabled) throws IOException {
            try {
                Key key = new Key(file, Files.readAttributes(file.toPath(), BasicFileAttributes.class, new LinkOption[0]), zc, isZipPathValidatorEnabled);
                synchronized (files) {
                    Source src = files.get(key);
                    if (src != null) {
                        src.refs++;
                        return src;
                    }
                    Source src2 = new Source(key, toDelete, zc);
                    synchronized (files) {
                        if (files.containsKey(key)) {
                            src2.close();
                            Source src3 = files.get(key);
                            src3.refs++;
                            return src3;
                        }
                        files.put(key, src2);
                        return src2;
                    }
                }
            } catch (InvalidPathException ipe) {
                throw new IOException(ipe);
            }
        }

        static void release(Source src) throws IOException {
            synchronized (files) {
                if (src != null) {
                    int i = src.refs - 1;
                    src.refs = i;
                    if (i == 0) {
                        files.remove(src.key);
                        src.close();
                    }
                }
            }
        }

        private Source(Key key, boolean toDelete, ZipCoder zc) throws IOException {
            boolean z = true;
            this.zc = zc;
            this.key = key;
            if (toDelete) {
                this.zfile = new RandomAccessFile(key.file, "r", true);
                key.file.delete();
            } else {
                this.zfile = new RandomAccessFile(key.file, "r", true);
            }
            try {
                initCEN(-1);
                byte[] buf = new byte[4];
                readFullyAt(buf, 0, 4, 0L);
                long locsig = ZipUtils.LOCSIG(buf);
                if (locsig != ZipConstants.LOCSIG) {
                    z = false;
                }
                this.startsWithLoc = z;
                if (locsig != ZipConstants.LOCSIG && locsig != ZipConstants.ENDSIG) {
                    String msg = "Entry at offset zero has invalid LFH signature " + Long.toHexString(locsig);
                    throw new ZipException(msg);
                }
            } catch (IOException x) {
                try {
                    this.zfile.close();
                } catch (IOException e) {
                }
                throw x;
            }
        }

        private void close() throws IOException {
            this.zfile.close();
            this.zfile = null;
            this.cen = null;
            this.entries = null;
            this.table = null;
            this.manifestPos = -1;
            this.manifestNum = 0;
            this.signatureMetaNames = null;
            this.metaVersions = EMPTY_META_VERSIONS;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int readFullyAt(byte[] buf, int off, int len, long pos) throws IOException {
            synchronized (this.zfile) {
                this.zfile.seek(pos);
                int N = len;
                while (N > 0) {
                    int n = Math.min(8192, N);
                    this.zfile.readFully(buf, off, n);
                    off += n;
                    N -= n;
                }
            }
            return len;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int readAt(byte[] buf, int off, int len, long pos) throws IOException {
            int read;
            synchronized (this.zfile) {
                this.zfile.seek(pos);
                read = this.zfile.read(buf, off, len);
            }
            return read;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        public static class End {
            long cenlen;
            long cenoff;
            int centot;
            long endpos;

            private End() {
            }
        }

        private End findEND() throws IOException {
            long j;
            int off;
            int len;
            int i;
            long locpos;
            long j2;
            int comlen;
            byte[] loc64;
            Source source = this;
            long ziplen = source.zfile.length();
            long j3 = 0;
            if (ziplen <= 0) {
                zerror("zip file is empty");
            }
            End end = new End();
            byte[] buf = new byte[128];
            if (ziplen - 65557 <= 0) {
                j = 0;
            } else {
                j = ziplen - 65557;
            }
            long minHDR = j;
            long minPos = minHDR - (buf.length - 22);
            long pos = ziplen - buf.length;
            while (pos >= minPos) {
                if (pos >= j3) {
                    off = 0;
                } else {
                    int off2 = (int) (-pos);
                    Arrays.fill(buf, 0, off2, (byte) 0);
                    off = off2;
                }
                int off3 = buf.length;
                int len2 = off3 - off;
                long pos2 = pos;
                int readFullyAt = readFullyAt(buf, off, len2, pos + off);
                int len3 = len2;
                if (readFullyAt != len3) {
                    zerror("zip END header not found");
                }
                int i2 = buf.length - 22;
                while (i2 >= 0) {
                    if (buf[i2 + 0] != 80 || buf[i2 + 1] != 75 || buf[i2 + 2] != 5 || buf[i2 + 3] != 6) {
                        len = len3;
                        i = i2;
                        locpos = ziplen;
                        j2 = j3;
                    } else {
                        byte[] endbuf = Arrays.copyOfRange(buf, i2, i2 + 22);
                        end.centot = ZipUtils.ENDTOT(endbuf);
                        end.cenlen = ZipUtils.ENDSIZ(endbuf);
                        end.cenoff = ZipUtils.ENDOFF(endbuf);
                        end.endpos = pos2 + i2;
                        int comlen2 = ZipUtils.ENDCOM(endbuf);
                        if (end.endpos + 22 + comlen2 == ziplen) {
                            comlen = comlen2;
                        } else {
                            byte[] sbuf = new byte[4];
                            long cenpos = end.endpos - end.cenlen;
                            long locpos2 = cenpos - end.cenoff;
                            j2 = 0;
                            if (cenpos < 0 || locpos2 < 0) {
                                len = len3;
                                i = i2;
                                locpos = ziplen;
                            } else {
                                comlen = comlen2;
                                len = len3;
                                i = i2;
                                if (readFullyAt(sbuf, 0, sbuf.length, cenpos) != 4) {
                                    locpos = ziplen;
                                } else if (ZipUtils.GETSIG(sbuf) == ZipConstants.CENSIG) {
                                    if (readFullyAt(sbuf, 0, sbuf.length, locpos2) != 4) {
                                        locpos = ziplen;
                                    } else if (ZipUtils.GETSIG(sbuf) != ZipConstants.LOCSIG) {
                                        locpos = ziplen;
                                    }
                                } else {
                                    locpos = ziplen;
                                }
                            }
                        }
                        int comlen3 = comlen;
                        if (comlen3 > 0) {
                            source.comment = new byte[comlen3];
                            if (readFullyAt(source.comment, 0, comlen3, end.endpos + 22) != comlen3) {
                                zerror("zip comment read failed");
                            }
                        }
                        try {
                            loc64 = new byte[20];
                        } catch (IOException e) {
                        }
                        if (end.endpos >= 20 && readFullyAt(loc64, 0, loc64.length, end.endpos - 20) == loc64.length && ZipUtils.GETSIG(loc64) == 117853008) {
                            long end64pos = ZipUtils.ZIP64_LOCOFF(loc64);
                            byte[] end64buf = new byte[56];
                            if (readFullyAt(end64buf, 0, end64buf.length, end64pos) == end64buf.length && ZipUtils.GETSIG(end64buf) == 101075792) {
                                long cenlen64 = ZipUtils.ZIP64_ENDSIZ(end64buf);
                                long cenoff64 = ZipUtils.ZIP64_ENDOFF(end64buf);
                                long centot64 = ZipUtils.ZIP64_ENDTOT(end64buf);
                                if ((cenlen64 != end.cenlen && end.cenlen != 4294967295L) || ((cenoff64 != end.cenoff && end.cenoff != 4294967295L) || (centot64 != end.centot && end.centot != 65535))) {
                                    return end;
                                }
                                end.cenlen = cenlen64;
                                end.cenoff = cenoff64;
                                end.centot = (int) centot64;
                                end.endpos = end64pos;
                                return end;
                            }
                            return end;
                        }
                        return end;
                    }
                    i2 = i - 1;
                    source = this;
                    j3 = j2;
                    ziplen = locpos;
                    len3 = len;
                }
                pos = pos2 - (buf.length - 22);
                source = this;
            }
            throw new ZipException("zip END header not found");
        }

        private void initCEN(int knownTotal) throws IOException {
            byte[] cen;
            int entriesLength;
            int tablelen;
            int[] table;
            if (knownTotal == -1) {
                End end = findEND();
                if (end.endpos == 0) {
                    this.locpos = 0L;
                    this.total = 0;
                    this.entries = new int[0];
                    this.cen = null;
                    return;
                }
                if (end.cenlen > end.endpos) {
                    zerror("invalid END header (bad central directory size)");
                }
                long cenpos = end.endpos - end.cenlen;
                this.locpos = cenpos - end.cenoff;
                if (this.locpos < 0) {
                    zerror("invalid END header (bad central directory offset)");
                }
                byte[] bArr = new byte[(int) (end.cenlen + 22)];
                this.cen = bArr;
                cen = bArr;
                if (readFullyAt(cen, 0, cen.length, cenpos) != end.cenlen + 22) {
                    zerror("read CEN tables failed");
                }
                this.total = end.centot;
            } else {
                cen = this.cen;
                this.total = knownTotal;
            }
            int entriesLength2 = this.total * 3;
            this.entries = new int[entriesLength2];
            int tablelen2 = (this.total / 2) | 1;
            this.tablelen = tablelen2;
            int[] table2 = new int[tablelen2];
            this.table = table2;
            Arrays.fill(table2, -1);
            ArrayList<Integer> signatureNames = null;
            Set<Integer> metaVersionsSet = null;
            int idx = 0;
            int pos = 0;
            int entryPos = 46;
            int limit = cen.length - 22;
            this.manifestNum = 0;
            Set<String> entriesNames = new HashSet<>();
            while (entryPos <= limit) {
                if (idx >= entriesLength2) {
                    initCEN(countCENHeaders(cen, limit));
                    return;
                }
                int nlen = checkAndAddEntry(pos, idx);
                ZipCoder zcp = zipCoderForPos(entryPos);
                String name = zcp.toString(cen, pos + 46, nlen);
                if (entriesNames.add(name)) {
                    entriesLength = entriesLength2;
                    tablelen = tablelen2;
                } else {
                    entriesLength = entriesLength2;
                    tablelen = tablelen2;
                    zerror("Duplicate entry name: " + name);
                }
                int nameIdx = 0;
                while (nameIdx < nlen) {
                    byte b = cen[pos + 46 + nameIdx];
                    if (b == 0) {
                        table = table2;
                        zerror("Filename contains NUL byte: " + name);
                    } else {
                        table = table2;
                    }
                    nameIdx++;
                    table2 = table;
                }
                int[] table3 = table2;
                if (this.key.isZipFilePathValidatorEnabled && !ZipPathValidator.isClear()) {
                    ZipPathValidator.getInstance().onZipEntryAccess(name);
                }
                idx += 3;
                if (isMetaName(cen, entryPos, nlen)) {
                    if (isManifestName(entryPos + 9, nlen - 9)) {
                        this.manifestPos = pos;
                        this.manifestNum++;
                    } else {
                        if (isSignatureRelated(entryPos, nlen)) {
                            if (signatureNames == null) {
                                signatureNames = new ArrayList<>(4);
                            }
                            signatureNames.add(Integer.valueOf(pos));
                        }
                        int version = getMetaVersion(entryPos + 9, nlen - 9);
                        if (version > 0) {
                            if (metaVersionsSet == null) {
                                metaVersionsSet = new TreeSet<>();
                            }
                            metaVersionsSet.add(Integer.valueOf(version));
                        }
                    }
                }
                pos = nextEntryPos(pos, entryPos, nlen);
                entryPos = pos + 46;
                entriesLength2 = entriesLength;
                tablelen2 = tablelen;
                table2 = table3;
            }
            this.total = idx / 3;
            if (signatureNames != null) {
                int len = signatureNames.size();
                this.signatureMetaNames = new int[len];
                for (int j = 0; j < len; j++) {
                    this.signatureMetaNames[j] = signatureNames.get(j).intValue();
                }
            }
            if (metaVersionsSet != null) {
                this.metaVersions = new int[metaVersionsSet.size()];
                int c = 0;
                Iterator<Integer> it = metaVersionsSet.iterator();
                while (it.hasNext()) {
                    this.metaVersions[c] = it.next().intValue();
                    c++;
                }
            } else {
                this.metaVersions = EMPTY_META_VERSIONS;
            }
            if (pos + 22 != cen.length) {
                zerror("invalid CEN header (bad header size)");
            }
        }

        private int nextEntryPos(int pos, int entryPos, int nlen) {
            return entryPos + nlen + ZipUtils.CENCOM(this.cen, pos) + ZipUtils.CENEXT(this.cen, pos);
        }

        private static void zerror(String msg) throws ZipException {
            throw new ZipException(msg);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int getEntryPos(String name, boolean addSlash) {
            if (this.total == 0) {
                return -1;
            }
            int hsh = ZipCoder.hash(name);
            int idx = this.table[(Integer.MAX_VALUE & hsh) % this.tablelen];
            while (idx != -1) {
                if (getEntryHash(idx) == hsh) {
                    int pos = getEntryPos(idx);
                    try {
                        ZipCoder zc = zipCoderForPos(pos);
                        String entry = zc.toString(this.cen, pos + 46, ZipUtils.CENNAM(this.cen, pos));
                        int entryLen = entry.length();
                        int nameLen = name.length();
                        if ((entryLen == nameLen && entry.equals(name)) || (addSlash && nameLen + 1 == entryLen && entry.startsWith(name) && entry.charAt(entryLen - 1) == '/')) {
                            return pos;
                        }
                    } catch (IllegalArgumentException e) {
                    }
                }
                idx = getEntryNext(idx);
            }
            return -1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public ZipCoder zipCoderForPos(int pos) {
            if (this.zc.isUTF8()) {
                return this.zc;
            }
            if ((ZipUtils.CENFLG(this.cen, pos) & 2048) != 0) {
                return ZipCoder.UTF8;
            }
            return this.zc;
        }

        private static boolean isMetaName(byte[] name, int off, int len) {
            if (len > 9 && name[(off + len) - 1] != 47) {
                int off2 = off + 1;
                if ((name[off] | 32) == 109) {
                    int off3 = off2 + 1;
                    if ((name[off2] | 32) == 101) {
                        off2 = off3 + 1;
                        if ((name[off3] | 32) == 116) {
                            int off4 = off2 + 1;
                            if ((name[off2] | 32) == 97) {
                                off2 = off4 + 1;
                                if (name[off4] == 45) {
                                    int off5 = off2 + 1;
                                    if ((name[off2] | 32) == 105) {
                                        off2 = off5 + 1;
                                        if ((name[off5] | 32) == 110) {
                                            int off6 = off2 + 1;
                                            if ((name[off2] | 32) == 102 && name[off6] == 47) {
                                                return true;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return $assertionsDisabled;
        }

        private boolean isManifestName(int off, int len) {
            byte[] name = this.cen;
            if (len == 11) {
                int off2 = off + 1;
                if ((name[off] | 32) == 109) {
                    int off3 = off2 + 1;
                    if ((name[off2] | 32) == 97) {
                        off2 = off3 + 1;
                        if ((name[off3] | 32) == 110) {
                            int off4 = off2 + 1;
                            if ((name[off2] | 32) == 105) {
                                off2 = off4 + 1;
                                if ((name[off4] | 32) == 102) {
                                    int off5 = off2 + 1;
                                    if ((name[off2] | 32) == 101) {
                                        off2 = off5 + 1;
                                        if ((name[off5] | 32) == 115) {
                                            int off6 = off2 + 1;
                                            if ((name[off2] | 32) == 116) {
                                                off2 = off6 + 1;
                                                if (name[off6] == 46) {
                                                    int off7 = off2 + 1;
                                                    if ((name[off2] | 32) == 109 && (name[off7] | 32) == 102) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return $assertionsDisabled;
        }

        private boolean isSignatureRelated(int off, int len) {
            byte[] name = this.cen;
            if (name[(off + len) - 3] == 46) {
                int b1 = name[(off + len) - 2] | 32;
                int b2 = name[(off + len) - 1] | 32;
                if ((b1 != 101 || b2 != 99) && (b1 != 115 || b2 != 102)) {
                    return $assertionsDisabled;
                }
                return true;
            }
            if (name[(off + len) - 4] != 46) {
                return $assertionsDisabled;
            }
            int b12 = name[(off + len) - 3] | 32;
            int b22 = name[(off + len) - 2] | 32;
            int b3 = name[(off + len) - 1] | 32;
            if ((b12 != 114 && b12 != 100) || b22 != 115 || b3 != 97) {
                return $assertionsDisabled;
            }
            return true;
        }

        private int getMetaVersion(int off, int len) {
            byte[] name = this.cen;
            int nend = off + len;
            if (len > 10 && name[(off + len) - 1] != 47) {
                int off2 = off + 1;
                if ((name[off] | 32) == 118) {
                    int off3 = off2 + 1;
                    if ((name[off2] | 32) == 101) {
                        off2 = off3 + 1;
                        if ((name[off3] | 32) == 114) {
                            int off4 = off2 + 1;
                            if ((name[off2] | 32) == 115) {
                                off2 = off4 + 1;
                                if ((name[off4] | 32) == 105) {
                                    int off5 = off2 + 1;
                                    if ((name[off2] | 32) == 111) {
                                        off2 = off5 + 1;
                                        if ((name[off5] | 32) == 110) {
                                            int off6 = off2 + 1;
                                            if ((name[off2] | 32) == 115) {
                                                off2 = off6 + 1;
                                                if (name[off6] == 47) {
                                                    int version = 0;
                                                    while (off2 < nend) {
                                                        int off7 = off2 + 1;
                                                        byte c = name[off2];
                                                        if (c == 47) {
                                                            return version;
                                                        }
                                                        if (c < 48 || c > 57 || ((version * 10) + c) - 48 <= 0) {
                                                            return 0;
                                                        }
                                                        off2 = off7;
                                                    }
                                                    return 0;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return 0;
        }

        private static int countCENHeaders(byte[] cen, int size) {
            int count = 0;
            int p = 0;
            while (p + 46 <= size) {
                count++;
                p += ZipUtils.CENNAM(cen, p) + 46 + ZipUtils.CENEXT(cen, p) + ZipUtils.CENCOM(cen, p);
            }
            return count;
        }
    }
}
