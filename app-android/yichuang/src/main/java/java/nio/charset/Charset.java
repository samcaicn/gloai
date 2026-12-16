package java.nio.charset;

import com.android.icu.charset.CharsetFactory;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.spi.CharsetProvider;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import jdk.internal.misc.VM;
import sun.nio.cs.ThreadLocalCoders;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class Charset implements Comparable<Charset> {
    private static volatile Charset defaultCharset;
    private Set<String> aliasSet = null;
    private final String[] aliases;
    private final String name;
    private static final String[] zeroAliases = new String[0];
    private static volatile Map.Entry<String, Charset> cache1 = null;
    private static final HashMap<String, Charset> cache2 = new HashMap<>();
    private static ThreadLocal<ThreadLocal<?>> gate = new ThreadLocal<>();

    /* renamed from: -$$Nest$smproviders, reason: not valid java name */
    static /* bridge */ /* synthetic */ Iterator m195$$Nest$smproviders() {
        return providers();
    }

    public abstract boolean contains(Charset charset);

    public abstract CharsetDecoder newDecoder();

    public abstract CharsetEncoder newEncoder();

    private static void checkName(String s) {
        int n = s.length();
        if (n == 0) {
            throw new IllegalCharsetNameException(s);
        }
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if ((c < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && ((c < '0' || c > '9') && ((c != '-' || i == 0) && ((c != '+' || i == 0) && ((c != ':' || i == 0) && ((c != '_' || i == 0) && (c != '.' || i == 0)))))))) {
                throw new IllegalCharsetNameException(s);
            }
        }
    }

    private static void cache(String charsetName, Charset cs) {
        synchronized (cache2) {
            String canonicalName = cs.name();
            Charset canonicalCharset = cache2.get(canonicalName);
            if (canonicalCharset != null) {
                cs = canonicalCharset;
            } else {
                cache2.put(canonicalName, cs);
                for (String alias : cs.aliases()) {
                    cache2.put(alias, cs);
                }
            }
            cache2.put(charsetName, cs);
        }
        cache1 = new AbstractMap.SimpleImmutableEntry(charsetName, cs);
    }

    private static Iterator<CharsetProvider> providers() {
        return new Iterator<CharsetProvider>() { // from class: java.nio.charset.Charset.1
            ServiceLoader<CharsetProvider> sl = ServiceLoader.load(CharsetProvider.class);
            Iterator<CharsetProvider> i = this.sl.iterator();
            CharsetProvider next = null;

            private boolean getNext() {
                while (this.next == null) {
                    try {
                    } catch (ServiceConfigurationError sce) {
                        if (!(sce.getCause() instanceof SecurityException)) {
                            throw sce;
                        }
                    }
                    if (!this.i.hasNext()) {
                        return false;
                    }
                    this.next = this.i.next();
                }
                return true;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return getNext();
            }

            @Override // java.util.Iterator
            public CharsetProvider next() {
                if (!getNext()) {
                    throw new NoSuchElementException();
                }
                CharsetProvider n = this.next;
                this.next = null;
                return n;
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        };
    }

    private static Charset lookupViaProviders(final String charsetName) {
        if (!VM.isBooted() || gate.get() != null) {
            return null;
        }
        try {
            gate.set(gate);
            return (Charset) AccessController.doPrivileged(new PrivilegedAction<Charset>() { // from class: java.nio.charset.Charset.2
                @Override // java.security.PrivilegedAction
                public Charset run() {
                    Iterator<CharsetProvider> i = Charset.m195$$Nest$smproviders();
                    while (i.hasNext()) {
                        CharsetProvider cp = i.next();
                        Charset cs = cp.charsetForName(String.this);
                        if (cs != null) {
                            return cs;
                        }
                    }
                    return null;
                }
            });
        } finally {
            gate.set(null);
        }
    }

    private static Charset lookup(String charsetName) {
        if (charsetName == null) {
            throw new IllegalArgumentException("Null charset name");
        }
        Map.Entry<String, Charset> cached = cache1;
        if (cached != null && charsetName.equals(cached.getKey())) {
            return cached.getValue();
        }
        return lookup2(charsetName);
    }

    private static Charset lookup2(String charsetName) {
        synchronized (cache2) {
            Charset cs = cache2.get(charsetName);
            if (cs != null) {
                cache1 = new AbstractMap.SimpleImmutableEntry(charsetName, cs);
                return cs;
            }
            Charset create = CharsetFactory.create(charsetName);
            Charset cs2 = create;
            if (create == null) {
                Charset lookupViaProviders = lookupViaProviders(charsetName);
                cs2 = lookupViaProviders;
                if (lookupViaProviders == null) {
                    checkName(charsetName);
                    return null;
                }
            }
            cache(charsetName, cs2);
            return cs2;
        }
    }

    public static boolean isSupported(String charsetName) {
        return lookup(charsetName) != null;
    }

    public static Charset forName(String charsetName) {
        Charset cs = lookup(charsetName);
        if (cs != null) {
            return cs;
        }
        throw new UnsupportedCharsetException(charsetName);
    }

    public static Charset forNameUEE(String charsetName) throws UnsupportedEncodingException {
        try {
            return forName(charsetName);
        } catch (Exception cause) {
            UnsupportedEncodingException ex = new UnsupportedEncodingException(charsetName);
            ex.initCause(cause);
            throw ex;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void put(Iterator<Charset> i, Map<String, Charset> m) {
        while (i.hasNext()) {
            Charset cs = i.next();
            if (!m.containsKey(cs.name())) {
                m.put(cs.name(), cs);
            }
        }
    }

    public static SortedMap<String, Charset> availableCharsets() {
        return (SortedMap) AccessController.doPrivileged(new PrivilegedAction<SortedMap<String, Charset>>() { // from class: java.nio.charset.Charset.3
            @Override // java.security.PrivilegedAction
            public SortedMap<String, Charset> run() {
                TreeMap<String, Charset> m = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
                for (String charsetName : CharsetFactory.getAvailableCharsetNames()) {
                    Charset charset = CharsetFactory.create(charsetName);
                    m.put(charset.name(), charset);
                }
                Iterator<CharsetProvider> i = Charset.m195$$Nest$smproviders();
                while (i.hasNext()) {
                    CharsetProvider cp = i.next();
                    Charset.put(cp.charsets(), m);
                }
                return Collections.unmodifiableSortedMap(m);
            }
        });
    }

    public static Charset defaultCharset() {
        if (defaultCharset == null) {
            synchronized (Charset.class) {
                defaultCharset = StandardCharsets.UTF_8;
            }
        }
        return defaultCharset;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Charset(String canonicalName, String[] aliases) {
        String[] as = (String[]) Objects.requireNonNullElse(aliases, zeroAliases);
        if (canonicalName != "ISO-8859-1" && canonicalName != "US-ASCII" && canonicalName != "UTF-8") {
            checkName(canonicalName);
            for (String str : as) {
                checkName(str);
            }
        }
        this.name = canonicalName;
        this.aliases = as;
    }

    public final String name() {
        return this.name;
    }

    public final Set<String> aliases() {
        if (this.aliasSet != null) {
            return this.aliasSet;
        }
        int n = this.aliases.length;
        HashSet<String> hs = new HashSet<>(n);
        for (int i = 0; i < n; i++) {
            hs.add(this.aliases[i]);
        }
        this.aliasSet = Collections.unmodifiableSet(hs);
        return this.aliasSet;
    }

    public String displayName() {
        return this.name;
    }

    public final boolean isRegistered() {
        return (this.name.startsWith("X-") || this.name.startsWith("x-")) ? false : true;
    }

    public String displayName(Locale locale) {
        return this.name;
    }

    public boolean canEncode() {
        return true;
    }

    public final CharBuffer decode(ByteBuffer bb) {
        try {
            return ThreadLocalCoders.decoderFor(this).onMalformedInput(CodingErrorAction.REPLACE).onUnmappableCharacter(CodingErrorAction.REPLACE).decode(bb);
        } catch (CharacterCodingException x) {
            throw new Error(x);
        }
    }

    public final ByteBuffer encode(CharBuffer cb) {
        try {
            return ThreadLocalCoders.encoderFor(this).onMalformedInput(CodingErrorAction.REPLACE).onUnmappableCharacter(CodingErrorAction.REPLACE).encode(cb);
        } catch (CharacterCodingException x) {
            throw new Error(x);
        }
    }

    public final ByteBuffer encode(String str) {
        return encode(CharBuffer.wrap(str));
    }

    @Override // java.lang.Comparable
    public final int compareTo(Charset that) {
        return name().compareToIgnoreCase(that.name());
    }

    public final int hashCode() {
        return name().hashCode();
    }

    public final boolean equals(Object ob) {
        if (!(ob instanceof Charset)) {
            return false;
        }
        if (this == ob) {
            return true;
        }
        return this.name.equals(((Charset) ob).name());
    }

    public final String toString() {
        return name();
    }
}
