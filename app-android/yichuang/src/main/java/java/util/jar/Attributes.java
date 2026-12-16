package java.util.jar;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.jar.Manifest;
import sun.util.logging.PlatformLogger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class Attributes implements Map<Object, Object>, Cloneable {
    protected Map<Object, Object> map;

    public Attributes() {
        this(11);
    }

    public Attributes(int size) {
        this.map = new LinkedHashMap(size);
    }

    public Attributes(Attributes attr) {
        this.map = new LinkedHashMap(attr);
    }

    @Override // java.util.Map
    public Object get(Object name) {
        return this.map.get(name);
    }

    public String getValue(String name) {
        return (String) get(Name.of(name));
    }

    public String getValue(Name name) {
        return (String) get(name);
    }

    @Override // java.util.Map
    public Object put(Object name, Object value) {
        return this.map.put((Name) name, (String) value);
    }

    public String putValue(String name, String value) {
        return (String) put(Name.of(name), value);
    }

    @Override // java.util.Map
    public Object remove(Object name) {
        return this.map.remove(name);
    }

    @Override // java.util.Map
    public boolean containsValue(Object value) {
        return this.map.containsValue(value);
    }

    @Override // java.util.Map
    public boolean containsKey(Object name) {
        return this.map.containsKey(name);
    }

    @Override // java.util.Map
    public void putAll(Map<?, ?> attr) {
        if (!Attributes.class.isInstance(attr)) {
            throw new ClassCastException();
        }
        for (Map.Entry<?, ?> me : attr.entrySet()) {
            put(me.getKey(), me.getValue());
        }
    }

    @Override // java.util.Map
    public void clear() {
        this.map.clear();
    }

    @Override // java.util.Map
    public int size() {
        return this.map.size();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    @Override // java.util.Map
    public Set<Object> keySet() {
        return this.map.keySet();
    }

    @Override // java.util.Map
    public Collection<Object> values() {
        return this.map.values();
    }

    @Override // java.util.Map
    public Set<Map.Entry<Object, Object>> entrySet() {
        return this.map.entrySet();
    }

    @Override // java.util.Map
    public boolean equals(Object o) {
        return this.map.equals(o);
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.map.hashCode();
    }

    public Object clone() {
        return new Attributes(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void write(DataOutputStream out) throws IOException {
        StringBuilder buffer = new StringBuilder(72);
        for (Map.Entry<Object, Object> e : entrySet()) {
            buffer.setLength(0);
            buffer.append(e.getKey().toString());
            buffer.append(": ");
            buffer.append(e.getValue());
            Manifest.println72(out, buffer.toString());
        }
        Manifest.println(out);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void writeMain(DataOutputStream out) throws IOException {
        StringBuilder buffer = new StringBuilder(72);
        String vername = Name.MANIFEST_VERSION.toString();
        String version = getValue(vername);
        if (version == null) {
            vername = Name.SIGNATURE_VERSION.toString();
            version = getValue(vername);
        }
        if (version != null) {
            buffer.append(vername);
            buffer.append(": ");
            buffer.append(version);
            out.write(buffer.toString().getBytes(StandardCharsets.UTF_8));
            Manifest.println(out);
        }
        for (Map.Entry<Object, Object> e : entrySet()) {
            String name = ((Name) e.getKey()).toString();
            if (version != null && !name.equalsIgnoreCase(vername)) {
                buffer.setLength(0);
                buffer.append(name);
                buffer.append(": ");
                buffer.append(e.getValue());
                Manifest.println72(out, buffer.toString());
            }
        }
        Manifest.println(out);
    }

    void read(Manifest.FastInputStream is, byte[] lbuf) throws IOException {
        read(is, lbuf, null, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int read(Manifest.FastInputStream is, byte[] lbuf, String filename, int lineNumber) throws IOException {
        String value;
        String value2;
        String name;
        ByteArrayOutputStream fullLine = new ByteArrayOutputStream();
        String name2 = null;
        int i = lineNumber;
        while (true) {
            int len = is.readLine(lbuf);
            if (len != -1) {
                int len2 = len - 1;
                byte c = lbuf[len2];
                int lineNumber2 = i + 1;
                if (c != 10 && c != 13) {
                    throw new IOException("line too long (" + Manifest.getErrorPosition(filename, lineNumber2) + ")");
                }
                if (len2 > 0 && lbuf[len2 - 1] == 13) {
                    len2--;
                }
                if (len2 == 0) {
                    return lineNumber2;
                }
                int i2 = 0;
                if (lbuf[0] != 32) {
                    while (true) {
                        int i3 = i2 + 1;
                        if (lbuf[i2] != 58) {
                            if (i3 >= len2) {
                                throw new IOException("invalid header field (" + Manifest.getErrorPosition(filename, lineNumber2) + ")");
                            }
                            i2 = i3;
                        } else {
                            int i4 = i3 + 1;
                            if (lbuf[i3] == 32) {
                                name2 = new String(lbuf, 0, i4 - 2, StandardCharsets.UTF_8);
                                if (is.peek() != 32) {
                                    value = new String(lbuf, i4, len2 - i4, StandardCharsets.UTF_8);
                                    value2 = null;
                                    name = name2;
                                } else {
                                    fullLine.reset();
                                    fullLine.write(lbuf, i4, len2 - i4);
                                    i = lineNumber2;
                                }
                            } else {
                                throw new IOException("invalid header field (" + Manifest.getErrorPosition(filename, lineNumber2) + ")");
                            }
                        }
                    }
                } else if (name2 != null) {
                    fullLine.write(lbuf, 1, len2 - 1);
                    if (is.peek() == 32) {
                        i = lineNumber2;
                    } else {
                        String value3 = fullLine.toString(StandardCharsets.UTF_8);
                        fullLine.reset();
                        value = value3;
                        value2 = 1;
                        name = name2;
                        try {
                            if (putValue(name, value) != null && value2 == null) {
                                PlatformLogger.getLogger("java.util.jar").warning("Duplicate name in Manifest: " + name + ".\nEnsure that the manifest does not have duplicate entries, and\nthat blank lines separate individual sections in both your\nmanifest and in the META-INF/MANIFEST.MF entry in the jar file.");
                            }
                            name2 = name;
                            i = lineNumber2;
                        } catch (IllegalArgumentException e) {
                            throw new IOException("invalid header field name: " + name + " (" + Manifest.getErrorPosition(filename, lineNumber2) + ")");
                        }
                    }
                } else {
                    throw new IOException("misplaced continuation line (" + Manifest.getErrorPosition(filename, lineNumber2) + ")");
                }
            } else {
                return i;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class Name {
        public static final Name CLASS_PATH;
        public static final Name CONTENT_TYPE;

        @Deprecated
        public static final Name EXTENSION_INSTALLATION;
        public static final Name EXTENSION_LIST;
        public static final Name EXTENSION_NAME;
        public static final Name IMPLEMENTATION_TITLE;

        @Deprecated
        public static final Name IMPLEMENTATION_URL;
        public static final Name IMPLEMENTATION_VENDOR;

        @Deprecated
        public static final Name IMPLEMENTATION_VENDOR_ID;
        public static final Name IMPLEMENTATION_VERSION;
        private static Map<String, Name> KNOWN_NAMES;
        public static final Name MAIN_CLASS;
        public static final Name MANIFEST_VERSION;
        public static final Name SEALED;
        public static final Name SIGNATURE_VERSION;
        public static final Name SPECIFICATION_TITLE;
        public static final Name SPECIFICATION_VENDOR;
        public static final Name SPECIFICATION_VERSION;
        private final int hashCode;
        private final String name;

        static final Name of(String name) {
            Name n = KNOWN_NAMES.get(name);
            if (n != null) {
                return n;
            }
            return new Name(name);
        }

        public Name(String name) {
            this.hashCode = hash(name);
            this.name = name.intern();
        }

        private final int hash(String name) {
            int i;
            Objects.requireNonNull(name, "name");
            int len = name.length();
            if (len > 70 || len == 0) {
                throw new IllegalArgumentException(name);
            }
            int h = 0;
            for (int i2 = 0; i2 < len; i2++) {
                char c = name.charAt(i2);
                if (c >= 'a' && c <= 'z') {
                    i = (h * 31) + (c - ' ');
                } else if ((c >= 'A' && c <= 'Z') || ((c >= '0' && c <= '9') || c == '_' || c == '-')) {
                    i = (h * 31) + c;
                } else {
                    throw new IllegalArgumentException(name);
                }
                h = i;
            }
            return h;
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o instanceof Name) {
                return ((Name) o).name.equalsIgnoreCase(this.name);
            }
            return false;
        }

        public int hashCode() {
            return this.hashCode;
        }

        public String toString() {
            return this.name;
        }

        private static void addName(Map<String, Name> names, Name name) {
            names.put(name.name, name);
        }

        static {
            if (KNOWN_NAMES == null) {
                MANIFEST_VERSION = new Name("Manifest-Version");
                SIGNATURE_VERSION = new Name("Signature-Version");
                CONTENT_TYPE = new Name("Content-Type");
                CLASS_PATH = new Name("Class-Path");
                MAIN_CLASS = new Name("Main-Class");
                SEALED = new Name("Sealed");
                EXTENSION_LIST = new Name("Extension-List");
                EXTENSION_NAME = new Name("Extension-Name");
                EXTENSION_INSTALLATION = new Name("Extension-Installation");
                IMPLEMENTATION_TITLE = new Name("Implementation-Title");
                IMPLEMENTATION_VERSION = new Name("Implementation-Version");
                IMPLEMENTATION_VENDOR = new Name("Implementation-Vendor");
                IMPLEMENTATION_VENDOR_ID = new Name("Implementation-Vendor-Id");
                IMPLEMENTATION_URL = new Name("Implementation-URL");
                SPECIFICATION_TITLE = new Name("Specification-Title");
                SPECIFICATION_VERSION = new Name("Specification-Version");
                SPECIFICATION_VENDOR = new Name("Specification-Vendor");
                HashMap<String, Name> names = new HashMap<>(64);
                addName(names, MANIFEST_VERSION);
                addName(names, SIGNATURE_VERSION);
                addName(names, CONTENT_TYPE);
                addName(names, CLASS_PATH);
                addName(names, MAIN_CLASS);
                addName(names, SEALED);
                addName(names, EXTENSION_LIST);
                addName(names, EXTENSION_NAME);
                addName(names, EXTENSION_INSTALLATION);
                addName(names, IMPLEMENTATION_TITLE);
                addName(names, IMPLEMENTATION_VERSION);
                addName(names, IMPLEMENTATION_VENDOR);
                addName(names, IMPLEMENTATION_VENDOR_ID);
                addName(names, IMPLEMENTATION_URL);
                addName(names, SPECIFICATION_TITLE);
                addName(names, SPECIFICATION_VERSION);
                addName(names, SPECIFICATION_VENDOR);
                addName(names, new Name("Add-Exports"));
                addName(names, new Name("Add-Opens"));
                addName(names, new Name("Launcher-Agent-Class"));
                addName(names, new Name("JavaFX-Application-Class"));
                addName(names, new Name("Name"));
                addName(names, new Name("Created-By"));
                addName(names, new Name("SHA1-Digest"));
                addName(names, new Name("SHA-256-Digest"));
                KNOWN_NAMES = Map.copyOf(names);
                return;
            }
            MANIFEST_VERSION = KNOWN_NAMES.get("Manifest-Version");
            SIGNATURE_VERSION = KNOWN_NAMES.get("Signature-Version");
            CONTENT_TYPE = KNOWN_NAMES.get("Content-Type");
            CLASS_PATH = KNOWN_NAMES.get("Class-Path");
            MAIN_CLASS = KNOWN_NAMES.get("Main-Class");
            SEALED = KNOWN_NAMES.get("Sealed");
            EXTENSION_LIST = KNOWN_NAMES.get("Extension-List");
            EXTENSION_NAME = KNOWN_NAMES.get("Extension-Name");
            EXTENSION_INSTALLATION = KNOWN_NAMES.get("Extension-Installation");
            IMPLEMENTATION_TITLE = KNOWN_NAMES.get("Implementation-Title");
            IMPLEMENTATION_VERSION = KNOWN_NAMES.get("Implementation-Version");
            IMPLEMENTATION_VENDOR = KNOWN_NAMES.get("Implementation-Vendor");
            IMPLEMENTATION_VENDOR_ID = KNOWN_NAMES.get("Implementation-Vendor-Id");
            IMPLEMENTATION_URL = KNOWN_NAMES.get("Implementation-URL");
            SPECIFICATION_TITLE = KNOWN_NAMES.get("Specification-Title");
            SPECIFICATION_VERSION = KNOWN_NAMES.get("Specification-Version");
            SPECIFICATION_VENDOR = KNOWN_NAMES.get("Specification-Vendor");
        }
    }
}
