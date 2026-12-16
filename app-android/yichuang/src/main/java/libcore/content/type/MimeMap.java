package libcore.content.type;

import android.annotation.SystemApi;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class MimeMap {
    private static volatile MemoizingSupplier<MimeMap> instanceSupplier = new MemoizingSupplier<>(new Supplier() { // from class: libcore.content.type.MimeMap$$ExternalSyntheticLambda0
        @Override // java.util.function.Supplier
        public final Object get() {
            MimeMap build;
            build = MimeMap.builder().addMimeMapping("application/pdf", "pdf").addMimeMapping("image/jpeg", "jpg").addMimeMapping("image/x-ms-bmp", "bmp").addMimeMapping("text/html", Arrays.asList("htm", "html")).addMimeMapping("text/plain", Arrays.asList("text", "txt")).addMimeMapping("text/x-java", "java").build();
            return build;
        }
    });
    private final Map<String, String> extToMime;
    private volatile int hashCode;
    private final Map<String, String> mimeToExt;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static Builder builder() {
        return new Builder();
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public Builder buildUpon() {
        return new Builder(this.mimeToExt, this.extToMime);
    }

    private MimeMap(Map<String, String> mimeToExt, Map<String, String> extToMime) {
        this.hashCode = 0;
        this.mimeToExt = (Map) Objects.requireNonNull(mimeToExt);
        this.extToMime = (Map) Objects.requireNonNull(extToMime);
        for (Map.Entry<String, String> entry : this.mimeToExt.entrySet()) {
            checkValidMimeType(entry.getKey());
            checkValidExtension(entry.getValue());
        }
        for (Map.Entry<String, String> entry2 : this.extToMime.entrySet()) {
            checkValidExtension(entry2.getKey());
            checkValidMimeType(entry2.getValue());
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static MimeMap getDefault() {
        return (MimeMap) Objects.requireNonNull(instanceSupplier.get());
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void setDefaultSupplier(Supplier<MimeMap> mimeMapSupplier) {
        instanceSupplier = new MemoizingSupplier<>((Supplier) Objects.requireNonNull(mimeMapSupplier));
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public final boolean hasExtension(String extension) {
        return guessMimeTypeFromExtension(extension) != null;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public final String guessMimeTypeFromExtension(String extension) {
        if (extension == null) {
            return null;
        }
        return this.extToMime.get(toLowerCase(extension));
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public final boolean hasMimeType(String mimeType) {
        return guessExtensionFromMimeType(mimeType) != null;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public final String guessExtensionFromMimeType(String mimeType) {
        if (mimeType == null) {
            return null;
        }
        return this.mimeToExt.get(toLowerCase(mimeType));
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public Set<String> mimeTypes() {
        return Collections.unmodifiableSet(this.mimeToExt.keySet());
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public Set<String> extensions() {
        return Collections.unmodifiableSet(this.extToMime.keySet());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String toLowerCase(String s) {
        return s.toLowerCase(Locale.ROOT);
    }

    public int hashCode() {
        if (this.hashCode == 0) {
            this.hashCode = this.mimeToExt.hashCode() + (this.extToMime.hashCode() * 31);
        }
        return this.hashCode;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof MimeMap)) {
            return false;
        }
        MimeMap that = (MimeMap) obj;
        return hashCode() == that.hashCode() && this.mimeToExt.equals(that.mimeToExt) && this.extToMime.equals(that.extToMime);
    }

    public String toString() {
        return "MimeMap[" + this.mimeToExt + ", " + this.extToMime + "]";
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public static final class Builder {
        private final Map<String, String> extToMime;
        private final Map<String, String> mimeToExt;

        Builder() {
            this.mimeToExt = new HashMap();
            this.extToMime = new HashMap();
        }

        Builder(Map<String, String> mimeToExt, Map<String, String> extToMime) {
            this.mimeToExt = new HashMap(mimeToExt);
            this.extToMime = new HashMap(extToMime);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
        public static class Element {
            final boolean keepExisting;
            final String mimeOrExt;

            private Element(String spec, boolean isMimeSpec) {
                if (spec.startsWith("?")) {
                    this.keepExisting = true;
                    this.mimeOrExt = MimeMap.toLowerCase(spec.substring(1));
                } else {
                    this.keepExisting = false;
                    this.mimeOrExt = MimeMap.toLowerCase(spec);
                }
                if (isMimeSpec) {
                    MimeMap.checkValidMimeType(this.mimeOrExt);
                } else {
                    MimeMap.checkValidExtension(this.mimeOrExt);
                }
            }

            public static Element ofMimeSpec(String s) {
                return new Element(s, true);
            }

            public static Element ofExtensionSpec(String s) {
                return new Element(s, false);
            }
        }

        private static String maybePut(Map<String, String> map, Element keyElement, String value) {
            if (keyElement.keepExisting) {
                return map.putIfAbsent(keyElement.mimeOrExt, value);
            }
            return map.put(keyElement.mimeOrExt, value);
        }

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        public Builder addMimeMapping(String mimeSpec, List<String> extensionSpecs) {
            Element mimeElement = Element.ofMimeSpec(mimeSpec);
            if (extensionSpecs.isEmpty()) {
                return this;
            }
            Element firstExtensionElement = Element.ofExtensionSpec(extensionSpecs.get(0));
            maybePut(this.mimeToExt, mimeElement, firstExtensionElement.mimeOrExt);
            maybePut(this.extToMime, firstExtensionElement, mimeElement.mimeOrExt);
            for (String spec : extensionSpecs.subList(1, extensionSpecs.size())) {
                Element element = Element.ofExtensionSpec(spec);
                maybePut(this.extToMime, element, mimeElement.mimeOrExt);
            }
            return this;
        }

        public Builder addMimeMapping(String mimeSpec, String extensionSpec) {
            return addMimeMapping(mimeSpec, Collections.singletonList(extensionSpec));
        }

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        public MimeMap build() {
            return new MimeMap(this.mimeToExt, this.extToMime);
        }

        public String toString() {
            return "MimeMap.Builder[" + this.mimeToExt + ", " + this.extToMime + "]";
        }
    }

    private static boolean isValidMimeTypeOrExtension(String s) {
        return s != null && !s.isEmpty() && s.indexOf(63) < 0 && s.indexOf(32) < 0 && s.indexOf(9) < 0 && s.equals(toLowerCase(s));
    }

    static void checkValidMimeType(String s) {
        if (!isValidMimeTypeOrExtension(s) || s.indexOf(47) < 0) {
            throw new IllegalArgumentException("Invalid MIME type: " + s);
        }
    }

    static void checkValidExtension(String s) {
        if (!isValidMimeTypeOrExtension(s) || s.indexOf(47) >= 0) {
            throw new IllegalArgumentException("Invalid extension: " + s);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    private static final class MemoizingSupplier<T> implements Supplier<T> {
        private volatile Supplier<T> mDelegate;
        private volatile boolean mInitialized = false;
        private volatile T mInstance;

        public MemoizingSupplier(Supplier<T> delegate) {
            this.mDelegate = delegate;
        }

        @Override // java.util.function.Supplier
        public T get() {
            if (!this.mInitialized) {
                synchronized (this) {
                    if (!this.mInitialized) {
                        this.mInstance = this.mDelegate.get();
                        this.mDelegate = null;
                        this.mInitialized = true;
                    }
                }
            }
            return this.mInstance;
        }
    }
}
