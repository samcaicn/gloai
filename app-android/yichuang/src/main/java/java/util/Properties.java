package java.util;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.StreamCorruptedException;
import java.io.Writer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.sql.Types;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import jdk.internal.access.SharedSecrets;
import jdk.internal.misc.Unsafe;
import jdk.internal.util.ArraysSupport;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class Properties extends Hashtable<Object, Object> {
    private static final Unsafe UNSAFE = Unsafe.getUnsafe();
    private static final long serialVersionUID = 4112578634029874840L;
    protected volatile Properties defaults;
    private volatile transient ConcurrentHashMap<Object, Object> map;

    public Properties() {
        this(null, 8);
    }

    public Properties(int initialCapacity) {
        this(null, initialCapacity);
    }

    public Properties(Properties defaults) {
        this(defaults, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private Properties(Properties defaults, int initialCapacity) {
        super((Void) null);
        this.map = new ConcurrentHashMap<>(initialCapacity);
        this.defaults = defaults;
        UNSAFE.storeFence();
    }

    public synchronized Object setProperty(String key, String value) {
        return put(key, value);
    }

    public synchronized void load(Reader reader) throws IOException {
        Objects.requireNonNull(reader, "reader parameter is null");
        load0(new LineReader(reader));
    }

    public synchronized void load(InputStream inStream) throws IOException {
        Objects.requireNonNull(inStream, "inStream parameter is null");
        load0(new LineReader(inStream));
    }

    private void load0(LineReader lr) throws IOException {
        StringBuilder outBuffer = new StringBuilder();
        while (true) {
            int limit = lr.readLine();
            if (limit >= 0) {
                int keyLen = 0;
                int valueStart = limit;
                boolean hasSep = false;
                boolean precedingBackslash = false;
                while (true) {
                    if (keyLen < limit) {
                        char c = lr.lineBuf[keyLen];
                        if ((c == '=' || c == ':') && !precedingBackslash) {
                            valueStart = keyLen + 1;
                            hasSep = true;
                            break;
                        } else {
                            if (Character.isWhitespace(c) && !precedingBackslash) {
                                valueStart = keyLen + 1;
                                break;
                            }
                            if (c == '\\') {
                                precedingBackslash = precedingBackslash ? false : true;
                            } else {
                                precedingBackslash = false;
                            }
                            keyLen++;
                        }
                    } else {
                        break;
                    }
                }
                while (valueStart < limit) {
                    char c2 = lr.lineBuf[valueStart];
                    if (!Character.isWhitespace(c2)) {
                        if (!hasSep && (c2 == '=' || c2 == ':')) {
                            hasSep = true;
                        }
                        String key = loadConvert(lr.lineBuf, 0, keyLen, outBuffer);
                        String value = loadConvert(lr.lineBuf, valueStart, limit - valueStart, outBuffer);
                        put(key, value);
                    }
                    valueStart++;
                }
                String key2 = loadConvert(lr.lineBuf, 0, keyLen, outBuffer);
                String value2 = loadConvert(lr.lineBuf, valueStart, limit - valueStart, outBuffer);
                put(key2, value2);
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class LineReader {
        private byte[] inByteBuf;
        private char[] inCharBuf;
        private int inLimit;
        private int inOff;
        private InputStream inStream;
        char[] lineBuf;
        private Reader reader;

        LineReader(InputStream inStream) {
            this.lineBuf = new char[1024];
            this.inLimit = 0;
            this.inOff = 0;
            this.inStream = inStream;
            this.inByteBuf = new byte[8192];
        }

        LineReader(Reader reader) {
            this.lineBuf = new char[1024];
            this.inLimit = 0;
            this.inOff = 0;
            this.reader = reader;
            this.inCharBuf = new char[8192];
        }

        int readLine() throws IOException {
            int off;
            int read;
            boolean z;
            boolean z2;
            int off2;
            int read2;
            int len = 0;
            int off3 = this.inOff;
            int limit = this.inLimit;
            boolean skipWhiteSpace = true;
            boolean appendedLineBegin = false;
            boolean precedingBackslash = false;
            boolean fromStream = this.inStream != null;
            byte[] byteBuf = this.inByteBuf;
            char[] charBuf = this.inCharBuf;
            char[] lineBuf = this.lineBuf;
            while (true) {
                if (off3 >= limit) {
                    if (fromStream) {
                        read2 = this.inStream.read(byteBuf);
                    } else {
                        read2 = this.reader.read(charBuf);
                    }
                    limit = read2;
                    this.inLimit = read2;
                    if (limit <= 0) {
                        if (len == 0) {
                            return -1;
                        }
                        return precedingBackslash ? len - 1 : len;
                    }
                    off3 = 0;
                }
                int off4 = off3 + 1;
                char c = fromStream ? (char) (byteBuf[off3] & Character.DIRECTIONALITY_UNDEFINED) : charBuf[off3];
                if (skipWhiteSpace) {
                    if (Character.isWhitespace(c) || (!appendedLineBegin && (c == '\r' || c == '\n'))) {
                        off3 = off4;
                    } else {
                        skipWhiteSpace = false;
                        appendedLineBegin = false;
                    }
                }
                if (len == 0 && (c == '#' || c == '!')) {
                    while (true) {
                        if (fromStream) {
                            while (off4 < limit) {
                                off2 = off4 + 1;
                                byte b = byteBuf[off4];
                                if (b <= 13 && (b == 13 || b == 10)) {
                                    break;
                                }
                                off4 = off2;
                            }
                            if (off4 == limit) {
                                int read3 = this.inStream.read(byteBuf);
                                limit = read3;
                                this.inLimit = read3;
                                if (limit <= 0) {
                                    return -1;
                                }
                                off4 = 0;
                            } else {
                                continue;
                            }
                        } else {
                            while (off4 < limit) {
                                off2 = off4 + 1;
                                char c2 = charBuf[off4];
                                if (c2 <= '\r' && (c2 == '\r' || c2 == '\n')) {
                                    break;
                                }
                                off4 = off2;
                            }
                            if (off4 == limit) {
                                int read4 = this.reader.read(charBuf);
                                limit = read4;
                                this.inLimit = read4;
                                if (limit <= 0) {
                                    return -1;
                                }
                                off4 = 0;
                            } else {
                                continue;
                            }
                        }
                    }
                    skipWhiteSpace = true;
                    off3 = off2;
                } else if (c != '\n' && c != '\r') {
                    int len2 = len + 1;
                    lineBuf[len] = c;
                    if (len2 != lineBuf.length) {
                        z = true;
                        z2 = false;
                    } else {
                        z = true;
                        char[] lineBuf2 = new char[ArraysSupport.newLength(len2, 1, len2)];
                        char[] lineBuf3 = this.lineBuf;
                        z2 = false;
                        System.arraycopy((Object) lineBuf3, 0, (Object) lineBuf2, 0, len2);
                        this.lineBuf = lineBuf2;
                        lineBuf = lineBuf2;
                    }
                    precedingBackslash = (c != '\\' || precedingBackslash) ? z2 : z;
                    len = len2;
                    off3 = off4;
                } else if (len == 0) {
                    skipWhiteSpace = true;
                    off3 = off4;
                } else {
                    if (off4 < limit) {
                        off = off4;
                    } else {
                        if (fromStream) {
                            read = this.inStream.read(byteBuf);
                        } else {
                            read = this.reader.read(charBuf);
                        }
                        limit = read;
                        this.inLimit = read;
                        off = 0;
                        if (limit <= 0) {
                            return precedingBackslash ? len - 1 : len;
                        }
                    }
                    if (precedingBackslash) {
                        len--;
                        skipWhiteSpace = true;
                        appendedLineBegin = true;
                        precedingBackslash = false;
                        if (c == '\r') {
                            if (fromStream) {
                                if (byteBuf[off] == 10) {
                                    off3 = off + 1;
                                }
                            } else if (charBuf[off] == '\n') {
                                off3 = off + 1;
                            }
                        }
                        off3 = off;
                    } else {
                        this.inOff = off;
                        return len;
                    }
                }
            }
        }
    }

    private String loadConvert(char[] in, int off, int len, StringBuilder out) {
        int i;
        int end = off + len;
        while (true) {
            if (off >= end) {
                break;
            }
            int off2 = off + 1;
            if (in[off] != '\\') {
                off = off2;
            } else {
                off = off2;
                break;
            }
        }
        if (off == end) {
            return new String(in, off, len);
        }
        out.setLength(0);
        int off3 = off - 1;
        out.append(in, off, off3 - off);
        while (off3 < end) {
            int off4 = off3 + 1;
            char aChar = in[off3];
            if (aChar == '\\') {
                int off5 = off4 + 1;
                char aChar2 = in[off4];
                if (aChar2 == 'u') {
                    if (off5 > end - 4) {
                        throw new IllegalArgumentException("Malformed \\uxxxx encoding.");
                    }
                    int value = 0;
                    int i2 = 0;
                    while (i2 < 4) {
                        int off6 = off5 + 1;
                        char aChar3 = in[off5];
                        switch (aChar3) {
                            case '0':
                            case '1':
                            case '2':
                            case '3':
                            case '4':
                            case '5':
                            case '6':
                            case '7':
                            case '8':
                            case '9':
                                i = ((value << 4) + aChar3) - 48;
                                break;
                            case 'A':
                            case 'B':
                            case 'C':
                            case 'D':
                            case 'E':
                            case Types.DATALINK /* 70 */:
                                i = (((value << 4) + 10) + aChar3) - 65;
                                break;
                            case 'a':
                            case 'b':
                            case 'c':
                            case 'd':
                            case 'e':
                            case 'f':
                                i = (((value << 4) + 10) + aChar3) - 97;
                                break;
                            default:
                                throw new IllegalArgumentException("Malformed \\uxxxx encoding.");
                        }
                        value = i;
                        i2++;
                        off5 = off6;
                    }
                    out.append((char) value);
                    off3 = off5;
                } else {
                    if (aChar2 == 't') {
                        aChar2 = '\t';
                    } else if (aChar2 == 'r') {
                        aChar2 = '\r';
                    } else if (aChar2 == 'n') {
                        aChar2 = '\n';
                    } else if (aChar2 == 'f') {
                        aChar2 = '\f';
                    }
                    out.append(aChar2);
                    off3 = off5;
                }
            } else {
                out.append(aChar);
                off3 = off4;
            }
        }
        return out.toString();
    }

    private String saveConvert(String theString, boolean escapeSpace, boolean escapeUnicode) {
        int len = theString.length();
        int bufLen = len * 2;
        if (bufLen < 0) {
            bufLen = Integer.MAX_VALUE;
        }
        StringBuilder outBuffer = new StringBuilder(bufLen);
        HexFormat hex = HexFormat.of().withUpperCase();
        for (int x = 0; x < len; x++) {
            char aChar = theString.charAt(x);
            if (aChar > '=' && aChar < 127) {
                if (aChar == '\\') {
                    outBuffer.append('\\');
                    outBuffer.append('\\');
                } else {
                    outBuffer.append(aChar);
                }
            } else {
                switch (aChar) {
                    case '\t':
                        outBuffer.append('\\');
                        outBuffer.append('t');
                        break;
                    case '\n':
                        outBuffer.append('\\');
                        outBuffer.append('n');
                        break;
                    case '\f':
                        outBuffer.append('\\');
                        outBuffer.append('f');
                        break;
                    case '\r':
                        outBuffer.append('\\');
                        outBuffer.append('r');
                        break;
                    case ' ':
                        if (x == 0 || escapeSpace) {
                            outBuffer.append('\\');
                        }
                        outBuffer.append(' ');
                        break;
                    case '!':
                    case '#':
                    case ':':
                    case '=':
                        outBuffer.append('\\');
                        outBuffer.append(aChar);
                        break;
                    default:
                        if ((aChar < ' ' || aChar > '~') & escapeUnicode) {
                            outBuffer.append("\\u");
                            outBuffer.append(hex.toHexDigits(aChar));
                            break;
                        } else {
                            outBuffer.append(aChar);
                            break;
                        }
                        break;
                }
            }
        }
        return outBuffer.toString();
    }

    private static void writeComments(BufferedWriter bw, String comments) throws IOException {
        HexFormat hex = HexFormat.of().withUpperCase();
        bw.write("#");
        int len = comments.length();
        int current = 0;
        int last = 0;
        while (current < len) {
            char c = comments.charAt(current);
            if (c > 255 || c == '\n' || c == '\r') {
                if (last != current) {
                    bw.write(comments.substring(last, current));
                }
                if (c > 255) {
                    bw.write("\\u");
                    bw.write(hex.toHexDigits(c));
                } else {
                    bw.newLine();
                    if (c == '\r' && current != len - 1 && comments.charAt(current + 1) == '\n') {
                        current++;
                    }
                    if (current == len - 1 || (comments.charAt(current + 1) != '#' && comments.charAt(current + 1) != '!')) {
                        bw.write("#");
                    }
                }
                last = current + 1;
            }
            current++;
        }
        if (last != current) {
            bw.write(comments.substring(last, current));
        }
        bw.newLine();
    }

    @Deprecated
    public void save(OutputStream out, String comments) {
        try {
            store(out, comments);
        } catch (IOException e) {
        }
    }

    public void store(Writer writer, String comments) throws IOException {
        store0(writer instanceof BufferedWriter ? (BufferedWriter) writer : new BufferedWriter(writer), comments, false);
    }

    public void store(OutputStream out, String comments) throws IOException {
        store0(new BufferedWriter(new OutputStreamWriter(out, StandardCharsets.ISO_8859_1)), comments, true);
    }

    private void store0(BufferedWriter bw, String comments, boolean escUnicode) throws IOException {
        if (comments != null) {
            writeComments(bw, comments);
        }
        bw.write("#" + new Date().toString());
        bw.newLine();
        synchronized (this) {
            for (Map.Entry<Object, Object> e : entrySet()) {
                String key = (String) e.getKey();
                String val = (String) e.getValue();
                bw.write(saveConvert(key, true, escUnicode) + "=" + saveConvert(val, false, escUnicode));
                bw.newLine();
            }
        }
        bw.flush();
    }

    public synchronized void loadFromXML(InputStream in) throws IOException, InvalidPropertiesFormatException {
        XMLUtils.load(this, (InputStream) Objects.requireNonNull(in));
        in.close();
    }

    public void storeToXML(OutputStream os, String comment) throws IOException {
        storeToXML(os, comment, StandardCharsets.UTF_8);
    }

    public void storeToXML(OutputStream os, String comment, String encoding) throws IOException {
        XMLUtils.save(this, (OutputStream) Objects.requireNonNull(os), comment, (String) Objects.requireNonNull(encoding));
    }

    public void storeToXML(OutputStream os, String comment, Charset charset) throws IOException {
        Objects.requireNonNull(os, "OutputStream");
        Objects.requireNonNull(charset, "Charset");
        storeToXML(os, comment, charset.name());
    }

    public String getProperty(String key) {
        Properties defaults;
        Object oval = this.map.get(key);
        String sval = oval instanceof String ? (String) oval : null;
        return (sval != null || (defaults = this.defaults) == null) ? sval : defaults.getProperty(key);
    }

    public String getProperty(String key, String defaultValue) {
        String val = getProperty(key);
        return val == null ? defaultValue : val;
    }

    public Enumeration<?> propertyNames() {
        Hashtable<String, Object> h = new Hashtable<>();
        enumerate(h);
        return h.keys();
    }

    public Set<String> stringPropertyNames() {
        Map<String, String> h = new HashMap<>();
        enumerateStringProperties(h);
        return Collections.unmodifiableSet(h.keySet());
    }

    public void list(PrintStream out) {
        out.println("-- listing properties --");
        Map<String, Object> h = new HashMap<>();
        enumerate(h);
        for (Map.Entry<String, Object> e : h.entrySet()) {
            String key = e.getKey();
            String val = (String) e.getValue();
            if (val.length() > 40) {
                val = val.substring(0, 37) + "...";
            }
            out.println(key + "=" + val);
        }
    }

    public void list(PrintWriter out) {
        out.println("-- listing properties --");
        Map<String, Object> h = new HashMap<>();
        enumerate(h);
        for (Map.Entry<String, Object> e : h.entrySet()) {
            String key = e.getKey();
            String val = (String) e.getValue();
            if (val.length() > 40) {
                val = val.substring(0, 37) + "...";
            }
            out.println(key + "=" + val);
        }
    }

    private void enumerate(Map<String, Object> h) {
        if (this.defaults != null) {
            this.defaults.enumerate(h);
        }
        for (Map.Entry<Object, Object> e : entrySet()) {
            String key = (String) e.getKey();
            h.put(key, e.getValue());
        }
    }

    private void enumerateStringProperties(Map<String, String> h) {
        if (this.defaults != null) {
            this.defaults.enumerateStringProperties(h);
        }
        for (Map.Entry<Object, Object> e : entrySet()) {
            Object k = e.getKey();
            Object v = e.getValue();
            if ((k instanceof String) && (v instanceof String)) {
                h.put((String) k, (String) v);
            }
        }
    }

    @Override // java.util.Hashtable, java.util.Dictionary, java.util.Map
    public int size() {
        return this.map.size();
    }

    @Override // java.util.Hashtable, java.util.Dictionary, java.util.Map
    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    @Override // java.util.Hashtable, java.util.Dictionary
    public Enumeration<Object> keys() {
        return Collections.enumeration(this.map.keySet());
    }

    @Override // java.util.Hashtable, java.util.Dictionary
    public Enumeration<Object> elements() {
        return Collections.enumeration(this.map.values());
    }

    @Override // java.util.Hashtable
    public boolean contains(Object value) {
        return this.map.contains(value);
    }

    @Override // java.util.Hashtable, java.util.Map
    public boolean containsValue(Object value) {
        return this.map.containsValue(value);
    }

    @Override // java.util.Hashtable, java.util.Map
    public boolean containsKey(Object key) {
        return this.map.containsKey(key);
    }

    @Override // java.util.Hashtable, java.util.Dictionary, java.util.Map
    public Object get(Object key) {
        return this.map.get(key);
    }

    @Override // java.util.Hashtable, java.util.Dictionary, java.util.Map
    public synchronized Object put(Object key, Object value) {
        return this.map.put(key, value);
    }

    @Override // java.util.Hashtable, java.util.Dictionary, java.util.Map
    public synchronized Object remove(Object key) {
        return this.map.remove(key);
    }

    @Override // java.util.Hashtable, java.util.Map
    public synchronized void putAll(Map<?, ?> t) {
        this.map.putAll(t);
    }

    @Override // java.util.Hashtable, java.util.Map
    public synchronized void clear() {
        this.map.clear();
    }

    @Override // java.util.Hashtable
    public synchronized String toString() {
        return this.map.toString();
    }

    @Override // java.util.Hashtable, java.util.Map
    public Set<Object> keySet() {
        return Collections.synchronizedSet(this.map.keySet(), this);
    }

    @Override // java.util.Hashtable, java.util.Map
    public Collection<Object> values() {
        return Collections.synchronizedCollection(this.map.values(), this);
    }

    @Override // java.util.Hashtable, java.util.Map
    public Set<Map.Entry<Object, Object>> entrySet() {
        return Collections.synchronizedSet(new EntrySet(this.map.entrySet()), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class EntrySet implements Set<Map.Entry<Object, Object>> {
        private Set<Map.Entry<Object, Object>> entrySet;

        private EntrySet(Set<Map.Entry<Object, Object>> entrySet) {
            this.entrySet = entrySet;
        }

        @Override // java.util.Set
        public int size() {
            return this.entrySet.size();
        }

        @Override // java.util.Set
        public boolean isEmpty() {
            return this.entrySet.isEmpty();
        }

        @Override // java.util.Set
        public boolean contains(Object o) {
            return this.entrySet.contains(o);
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            return this.entrySet.toArray();
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) this.entrySet.toArray(tArr);
        }

        @Override // java.util.Set
        public void clear() {
            this.entrySet.clear();
        }

        @Override // java.util.Set
        public boolean remove(Object o) {
            return this.entrySet.remove(o);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(Map.Entry<Object, Object> e) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends Map.Entry<Object, Object>> c) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> c) {
            return this.entrySet.containsAll(c);
        }

        @Override // java.util.Set
        public boolean equals(Object o) {
            return o == this || this.entrySet.equals(o);
        }

        @Override // java.util.Set
        public int hashCode() {
            return this.entrySet.hashCode();
        }

        public String toString() {
            return this.entrySet.toString();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> c) {
            return this.entrySet.removeAll(c);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> c) {
            return this.entrySet.retainAll(c);
        }

        @Override // java.util.Set
        public Iterator<Map.Entry<Object, Object>> iterator() {
            return this.entrySet.iterator();
        }
    }

    @Override // java.util.Hashtable, java.util.Map
    public synchronized boolean equals(Object o) {
        return this.map.equals(o);
    }

    @Override // java.util.Hashtable, java.util.Map
    public synchronized int hashCode() {
        return this.map.hashCode();
    }

    @Override // java.util.Hashtable, java.util.Map
    public Object getOrDefault(Object key, Object defaultValue) {
        return this.map.getOrDefault(key, defaultValue);
    }

    @Override // java.util.Hashtable, java.util.Map
    public synchronized void forEach(BiConsumer<? super Object, ? super Object> action) {
        this.map.forEach(action);
    }

    @Override // java.util.Hashtable, java.util.Map
    public synchronized void replaceAll(BiFunction<? super Object, ? super Object, ?> function) {
        this.map.replaceAll(function);
    }

    @Override // java.util.Hashtable, java.util.Map
    public synchronized Object putIfAbsent(Object key, Object value) {
        return this.map.putIfAbsent(key, value);
    }

    @Override // java.util.Hashtable, java.util.Map
    public synchronized boolean remove(Object key, Object value) {
        return this.map.remove(key, value);
    }

    @Override // java.util.Hashtable, java.util.Map
    public synchronized boolean replace(Object key, Object oldValue, Object newValue) {
        return this.map.replace(key, oldValue, newValue);
    }

    @Override // java.util.Hashtable, java.util.Map
    public synchronized Object replace(Object key, Object value) {
        return this.map.replace(key, value);
    }

    @Override // java.util.Hashtable, java.util.Map
    public synchronized Object computeIfAbsent(Object key, Function<? super Object, ?> mappingFunction) {
        return this.map.computeIfAbsent(key, mappingFunction);
    }

    @Override // java.util.Hashtable, java.util.Map
    public synchronized Object computeIfPresent(Object key, BiFunction<? super Object, ? super Object, ?> remappingFunction) {
        return this.map.computeIfPresent(key, remappingFunction);
    }

    @Override // java.util.Hashtable, java.util.Map
    public synchronized Object compute(Object key, BiFunction<? super Object, ? super Object, ?> remappingFunction) {
        return this.map.compute(key, remappingFunction);
    }

    @Override // java.util.Hashtable, java.util.Map
    public synchronized Object merge(Object key, Object value, BiFunction<? super Object, ? super Object, ?> remappingFunction) {
        return this.map.merge(key, value, remappingFunction);
    }

    @Override // java.util.Hashtable
    protected void rehash() {
    }

    @Override // java.util.Hashtable
    public synchronized Object clone() {
        Properties clone;
        clone = (Properties) cloneHashtable();
        clone.map = new ConcurrentHashMap<>(this.map);
        return clone;
    }

    @Override // java.util.Hashtable
    void writeHashtable(ObjectOutputStream s) throws IOException {
        ConcurrentHashMap<Object, Object> map = this.map;
        List<Object> entryStack = new ArrayList<>(map.size() * 2);
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            entryStack.add(entry.getValue());
            entryStack.add(entry.getKey());
        }
        int count = entryStack.size() / 2;
        int length = ((int) (count / 0.75f)) + (count / 20) + 3;
        if (length > count && (length & 1) == 0) {
            length--;
        }
        synchronized (map) {
            defaultWriteHashtable(s, length, 0.75f);
        }
        s.writeInt(length);
        s.writeInt(count);
        for (int i = entryStack.size() - 1; i >= 0; i--) {
            s.writeObject(entryStack.get(i));
        }
    }

    @Override // java.util.Hashtable
    void readHashtable(ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        s.readInt();
        int elements = s.readInt();
        if (elements < 0) {
            throw new StreamCorruptedException("Illegal # of Elements: " + elements);
        }
        SharedSecrets.getJavaObjectInputStreamAccess().checkArray(s, Map.Entry[].class, HashMap.tableSizeFor((int) (elements / 0.75d)));
        ConcurrentHashMap<Object, Object> map = new ConcurrentHashMap<>(elements);
        while (elements > 0) {
            Object key = s.readObject();
            Object value = s.readObject();
            map.put(key, value);
            elements--;
        }
        this.map = map;
    }
}
