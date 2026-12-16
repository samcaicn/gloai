package java.security;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import sun.security.pkcs.PKCS9Attribute;
import sun.security.util.Debug;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class Provider extends Properties {
    private static final String ALIAS_PREFIX_LOWER = "alg.alias.";
    private static final Map<String, EngineDescription> knownEngines;
    private static volatile ServiceKey previousKey = null;
    static final long serialVersionUID = -4298000515446427739L;
    private String info;
    private transient boolean initialized;
    private transient boolean legacyChanged;
    private transient Map<ServiceKey, Service> legacyMap;
    private transient Map<String, String> legacyStrings;
    private String name;
    private transient Map<ServiceKey, Service> serviceMap;
    private transient Set<Service> serviceSet;
    private transient boolean servicesChanged;
    private double version;
    private static final Debug debug = Debug.getInstance("provider", "Provider");
    private static final Object[] EMPTY = new Object[0];
    private static final String ALIAS_PREFIX = "Alg.Alias.";
    private static final int ALIAS_LENGTH = ALIAS_PREFIX.length();
    private volatile boolean registered = false;
    private transient Set<Map.Entry<Object, Object>> entrySet = null;
    private transient int entrySetCallCount = 0;

    static {
        String str = String.EMPTY;
        previousKey = new ServiceKey(str, str, false);
        knownEngines = new HashMap();
        addEngine("AlgorithmParameterGenerator", false, null);
        addEngine("AlgorithmParameters", false, null);
        addEngine("KeyFactory", false, null);
        addEngine("KeyPairGenerator", false, null);
        addEngine("KeyStore", false, null);
        addEngine(PKCS9Attribute.MESSAGE_DIGEST_STR, false, null);
        addEngine("SecureRandom", false, "java.security.SecureRandomParameters");
        addEngine("Signature", true, null);
        addEngine("CertificateFactory", false, null);
        addEngine("CertPathBuilder", false, null);
        addEngine("CertPathValidator", false, null);
        addEngine("CertStore", false, "java.security.cert.CertStoreParameters");
        addEngine("Cipher", true, null);
        addEngine("ExemptionMechanism", false, null);
        addEngine("Mac", true, null);
        addEngine("KeyAgreement", true, null);
        addEngine("KeyGenerator", false, null);
        addEngine("SecretKeyFactory", false, null);
        addEngine("KeyManagerFactory", false, null);
        addEngine("SSLContext", false, null);
        addEngine("TrustManagerFactory", false, null);
        addEngine("GssApiMechanism", false, null);
        addEngine("SaslClientFactory", false, null);
        addEngine("SaslServerFactory", false, null);
        addEngine("Policy", false, "java.security.Policy$Parameters");
        addEngine("Configuration", false, "javax.security.auth.login.Configuration$Parameters");
        addEngine("XMLSignatureFactory", false, null);
        addEngine("KeyInfoFactory", false, null);
        addEngine("TransformService", false, null);
        addEngine("TerminalFactory", false, "java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Provider(String name, double version, String info) {
        this.name = name;
        this.version = version;
        this.info = info;
        putId();
        this.initialized = true;
    }

    public String getName() {
        return this.name;
    }

    public double getVersion() {
        return this.version;
    }

    public String getInfo() {
        return this.info;
    }

    @Override // java.util.Properties, java.util.Hashtable
    public String toString() {
        return this.name + " version " + this.version;
    }

    @Override // java.util.Properties, java.util.Hashtable, java.util.Map
    public synchronized void clear() {
        check("clearProviderProperties." + this.name);
        if (debug != null) {
            debug.println("Remove " + this.name + " provider properties");
        }
        implClear();
    }

    @Override // java.util.Properties
    public synchronized void load(InputStream inStream) throws IOException {
        check("putProviderProperty." + this.name);
        if (debug != null) {
            debug.println("Load " + this.name + " provider properties");
        }
        Properties tempProperties = new Properties();
        tempProperties.load(inStream);
        implPutAll(tempProperties);
    }

    @Override // java.util.Properties, java.util.Hashtable, java.util.Map
    public synchronized void putAll(Map<?, ?> t) {
        check("putProviderProperty." + this.name);
        if (debug != null) {
            debug.println("Put all " + this.name + " provider properties");
        }
        implPutAll(t);
    }

    @Override // java.util.Properties, java.util.Hashtable, java.util.Map
    public synchronized Set<Map.Entry<Object, Object>> entrySet() {
        checkInitialized();
        if (this.entrySet == null) {
            int i = this.entrySetCallCount;
            this.entrySetCallCount = i + 1;
            if (i == 0) {
                this.entrySet = Collections.unmodifiableMap(this).entrySet();
            } else {
                return super.entrySet();
            }
        }
        if (this.entrySetCallCount != 2) {
            throw new RuntimeException("Internal error.");
        }
        return this.entrySet;
    }

    @Override // java.util.Properties, java.util.Hashtable, java.util.Map
    public Set<Object> keySet() {
        checkInitialized();
        return Collections.unmodifiableSet(super.keySet());
    }

    @Override // java.util.Properties, java.util.Hashtable, java.util.Map
    public Collection<Object> values() {
        checkInitialized();
        return Collections.unmodifiableCollection(super.values());
    }

    @Override // java.util.Properties, java.util.Hashtable, java.util.Dictionary, java.util.Map
    public synchronized Object put(Object key, Object value) {
        check("putProviderProperty." + this.name);
        if (debug != null) {
            debug.println("Set " + this.name + " provider property [" + key + "/" + value + "]");
        }
        return implPut(key, value);
    }

    @Override // java.util.Properties, java.util.Hashtable, java.util.Map
    public synchronized Object putIfAbsent(Object key, Object value) {
        check("putProviderProperty." + this.name);
        if (debug != null) {
            debug.println("Set " + this.name + " provider property [" + key + "/" + value + "]");
        }
        return implPutIfAbsent(key, value);
    }

    @Override // java.util.Properties, java.util.Hashtable, java.util.Dictionary, java.util.Map
    public synchronized Object remove(Object key) {
        check("removeProviderProperty." + this.name);
        if (debug != null) {
            debug.println("Remove " + this.name + " provider property " + key);
        }
        return implRemove(key);
    }

    @Override // java.util.Properties, java.util.Hashtable, java.util.Map
    public synchronized boolean remove(Object key, Object value) {
        check("removeProviderProperty." + this.name);
        if (debug != null) {
            debug.println("Remove " + this.name + " provider property " + key);
        }
        return implRemove(key, value);
    }

    @Override // java.util.Properties, java.util.Hashtable, java.util.Map
    public synchronized boolean replace(Object key, Object oldValue, Object newValue) {
        check("putProviderProperty." + this.name);
        if (debug != null) {
            debug.println("Replace " + this.name + " provider property " + key);
        }
        return implReplace(key, oldValue, newValue);
    }

    @Override // java.util.Properties, java.util.Hashtable, java.util.Map
    public synchronized Object replace(Object key, Object value) {
        check("putProviderProperty." + this.name);
        if (debug != null) {
            debug.println("Replace " + this.name + " provider property " + key);
        }
        return implReplace(key, value);
    }

    @Override // java.util.Properties, java.util.Hashtable, java.util.Map
    public synchronized void replaceAll(BiFunction<? super Object, ? super Object, ? extends Object> function) {
        check("putProviderProperty." + this.name);
        if (debug != null) {
            debug.println("ReplaceAll " + this.name + " provider property ");
        }
        implReplaceAll(function);
    }

    @Override // java.util.Properties, java.util.Hashtable, java.util.Map
    public synchronized Object compute(Object key, BiFunction<? super Object, ? super Object, ? extends Object> remappingFunction) {
        check("putProviderProperty." + this.name);
        check("removeProviderProperty" + this.name);
        if (debug != null) {
            debug.println("Compute " + this.name + " provider property " + key);
        }
        return implCompute(key, remappingFunction);
    }

    @Override // java.util.Properties, java.util.Hashtable, java.util.Map
    public synchronized Object computeIfAbsent(Object key, Function<? super Object, ? extends Object> mappingFunction) {
        check("putProviderProperty." + this.name);
        check("removeProviderProperty" + this.name);
        if (debug != null) {
            debug.println("ComputeIfAbsent " + this.name + " provider property " + key);
        }
        return implComputeIfAbsent(key, mappingFunction);
    }

    @Override // java.util.Properties, java.util.Hashtable, java.util.Map
    public synchronized Object computeIfPresent(Object key, BiFunction<? super Object, ? super Object, ? extends Object> remappingFunction) {
        check("putProviderProperty." + this.name);
        check("removeProviderProperty" + this.name);
        if (debug != null) {
            debug.println("ComputeIfPresent " + this.name + " provider property " + key);
        }
        return implComputeIfPresent(key, remappingFunction);
    }

    @Override // java.util.Properties, java.util.Hashtable, java.util.Map
    public synchronized Object merge(Object key, Object value, BiFunction<? super Object, ? super Object, ? extends Object> remappingFunction) {
        check("putProviderProperty." + this.name);
        check("removeProviderProperty" + this.name);
        if (debug != null) {
            debug.println("Merge " + this.name + " provider property " + key);
        }
        return implMerge(key, value, remappingFunction);
    }

    @Override // java.util.Properties, java.util.Hashtable, java.util.Dictionary, java.util.Map
    public Object get(Object key) {
        checkInitialized();
        return super.get(key);
    }

    @Override // java.util.Properties, java.util.Hashtable, java.util.Map
    public synchronized Object getOrDefault(Object key, Object defaultValue) {
        checkInitialized();
        return super.getOrDefault(key, defaultValue);
    }

    @Override // java.util.Properties, java.util.Hashtable, java.util.Map
    public synchronized void forEach(BiConsumer<? super Object, ? super Object> action) {
        checkInitialized();
        super.forEach(action);
    }

    @Override // java.util.Properties, java.util.Hashtable, java.util.Dictionary
    public Enumeration<Object> keys() {
        checkInitialized();
        return super.keys();
    }

    @Override // java.util.Properties, java.util.Hashtable, java.util.Dictionary
    public Enumeration<Object> elements() {
        checkInitialized();
        return super.elements();
    }

    @Override // java.util.Properties
    public String getProperty(String key) {
        checkInitialized();
        return super.getProperty(key);
    }

    private void checkInitialized() {
        if (!this.initialized) {
            throw new IllegalStateException();
        }
    }

    private void check(String directive) {
        checkInitialized();
        SecurityManager security = System.getSecurityManager();
        if (security != null) {
            security.checkSecurityAccess(directive);
        }
    }

    private void putId() {
        super.put("Provider.id name", String.valueOf(this.name));
        super.put("Provider.id version", String.valueOf(this.version));
        super.put("Provider.id info", String.valueOf(this.info));
        super.put("Provider.id className", getClass().getName());
    }

    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        this.registered = false;
        Map<Object, Object> copy = new HashMap<>();
        for (Map.Entry<Object, Object> entry : super.entrySet()) {
            copy.put(entry.getKey(), entry.getValue());
        }
        this.defaults = null;
        in.defaultReadObject();
        implClear();
        this.initialized = true;
        putAll(copy);
    }

    private boolean checkLegacy(Object key) {
        if (this.registered) {
            Security.increaseVersion();
        }
        String keyString = (String) key;
        if (keyString.startsWith("Provider.")) {
            return false;
        }
        this.legacyChanged = true;
        if (this.legacyStrings == null) {
            this.legacyStrings = new LinkedHashMap();
        }
        return true;
    }

    private void implPutAll(Map<?, ?> t) {
        for (Map.Entry<?, ?> e : t.entrySet()) {
            implPut(e.getKey(), e.getValue());
        }
        if (this.registered) {
            Security.increaseVersion();
        }
    }

    private Object implRemove(Object key) {
        if (key instanceof String) {
            if (!checkLegacy(key)) {
                return null;
            }
            this.legacyStrings.remove((String) key);
        }
        return super.remove(key);
    }

    private boolean implRemove(Object key, Object value) {
        if ((key instanceof String) && (value instanceof String)) {
            if (!checkLegacy(key)) {
                return false;
            }
            this.legacyStrings.remove((String) key, value);
        }
        return super.remove(key, value);
    }

    private boolean implReplace(Object key, Object oldValue, Object newValue) {
        if ((key instanceof String) && (oldValue instanceof String) && (newValue instanceof String)) {
            if (!checkLegacy(key)) {
                return false;
            }
            this.legacyStrings.replace((String) key, (String) oldValue, (String) newValue);
        }
        return super.replace(key, oldValue, newValue);
    }

    private Object implReplace(Object key, Object value) {
        if ((key instanceof String) && (value instanceof String)) {
            if (!checkLegacy(key)) {
                return null;
            }
            this.legacyStrings.replace((String) key, (String) value);
        }
        return super.replace(key, value);
    }

    private void implReplaceAll(BiFunction<? super Object, ? super Object, ? extends Object> function) {
        this.legacyChanged = true;
        if (this.legacyStrings == null) {
            this.legacyStrings = new LinkedHashMap();
        } else {
            this.legacyStrings.replaceAll(function);
        }
        super.replaceAll(function);
    }

    private Object implMerge(Object key, Object value, BiFunction<? super Object, ? super Object, ? extends Object> remappingFunction) {
        if ((key instanceof String) && (value instanceof String)) {
            if (!checkLegacy(key)) {
                return null;
            }
            this.legacyStrings.merge((String) key, (String) value, remappingFunction);
        }
        return super.merge(key, value, remappingFunction);
    }

    private Object implCompute(Object key, BiFunction<? super Object, ? super Object, ? extends Object> remappingFunction) {
        if (key instanceof String) {
            if (!checkLegacy(key)) {
                return null;
            }
            this.legacyStrings.compute((String) key, remappingFunction);
        }
        return super.compute(key, remappingFunction);
    }

    private Object implComputeIfAbsent(Object key, Function<? super Object, ? extends Object> mappingFunction) {
        if (key instanceof String) {
            if (!checkLegacy(key)) {
                return null;
            }
            this.legacyStrings.computeIfAbsent((String) key, mappingFunction);
        }
        return super.computeIfAbsent(key, mappingFunction);
    }

    private Object implComputeIfPresent(Object key, BiFunction<? super Object, ? super Object, ? extends Object> remappingFunction) {
        if (key instanceof String) {
            if (!checkLegacy(key)) {
                return null;
            }
            this.legacyStrings.computeIfPresent((String) key, remappingFunction);
        }
        return super.computeIfPresent(key, remappingFunction);
    }

    private Object implPut(Object key, Object value) {
        if ((key instanceof String) && (value instanceof String)) {
            if (!checkLegacy(key)) {
                return null;
            }
            this.legacyStrings.put((String) key, (String) value);
        }
        return super.put(key, value);
    }

    private Object implPutIfAbsent(Object key, Object value) {
        if ((key instanceof String) && (value instanceof String)) {
            if (!checkLegacy(key)) {
                return null;
            }
            this.legacyStrings.putIfAbsent((String) key, (String) value);
        }
        return super.putIfAbsent(key, value);
    }

    private void implClear() {
        if (this.legacyStrings != null) {
            this.legacyStrings.clear();
        }
        if (this.legacyMap != null) {
            this.legacyMap.clear();
        }
        if (this.serviceMap != null) {
            this.serviceMap.clear();
        }
        this.legacyChanged = false;
        this.servicesChanged = false;
        this.serviceSet = null;
        super.clear();
        putId();
        if (this.registered) {
            Security.increaseVersion();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class ServiceKey {
        private final String algorithm;
        private final String originalAlgorithm;
        private final String type;

        private ServiceKey(String type, String algorithm, boolean intern) {
            this.type = type;
            this.originalAlgorithm = algorithm;
            String algorithm2 = algorithm.toUpperCase(Locale.ENGLISH);
            this.algorithm = intern ? algorithm2.intern() : algorithm2;
        }

        public int hashCode() {
            return this.type.hashCode() + this.algorithm.hashCode();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ServiceKey)) {
                return false;
            }
            ServiceKey other = (ServiceKey) obj;
            return this.type.equals(other.type) && this.algorithm.equals(other.algorithm);
        }

        boolean matches(String type, String algorithm) {
            return this.type == type && this.originalAlgorithm == algorithm;
        }
    }

    private void ensureLegacyParsed() {
        if (!this.legacyChanged || this.legacyStrings == null) {
            return;
        }
        this.serviceSet = null;
        if (this.legacyMap == null) {
            this.legacyMap = new LinkedHashMap();
        } else {
            this.legacyMap.clear();
        }
        for (Map.Entry<String, String> entry : this.legacyStrings.entrySet()) {
            parseLegacyPut(entry.getKey(), entry.getValue());
        }
        removeInvalidServices(this.legacyMap);
        this.legacyChanged = false;
    }

    private void removeInvalidServices(Map<ServiceKey, Service> map) {
        Iterator<Map.Entry<ServiceKey, Service>> t = map.entrySet().iterator();
        while (t.hasNext()) {
            Service s = t.next().getValue();
            if (!s.isValid()) {
                t.remove();
            }
        }
    }

    private String[] getTypeAndAlgorithm(String key) {
        int i = key.indexOf(".");
        if (i < 1) {
            if (debug != null) {
                debug.println("Ignoring invalid entry in provider " + this.name + ":" + key);
                return null;
            }
            return null;
        }
        String type = key.substring(0, i);
        String alg = key.substring(i + 1);
        return new String[]{type, alg};
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void parseLegacyPut(String str, String str2) {
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        boolean z = true;
        if (str.toLowerCase(Locale.ENGLISH).startsWith(ALIAS_PREFIX_LOWER)) {
            String[] typeAndAlgorithm = getTypeAndAlgorithm(str.substring(ALIAS_LENGTH));
            if (typeAndAlgorithm == null) {
                return;
            }
            String engineName = getEngineName(typeAndAlgorithm[0]);
            String intern = typeAndAlgorithm[1].intern();
            ServiceKey serviceKey = new ServiceKey(engineName, str2, z);
            Service service = this.legacyMap.get(serviceKey);
            if (service == null) {
                service = new Service();
                service.type = engineName;
                service.algorithm = str2;
                this.legacyMap.put(serviceKey, service);
            }
            this.legacyMap.put(new ServiceKey(engineName, intern, z), service);
            service.addAlias(intern);
            return;
        }
        String[] typeAndAlgorithm2 = getTypeAndAlgorithm(str);
        if (typeAndAlgorithm2 == null) {
            return;
        }
        int indexOf = typeAndAlgorithm2[1].indexOf(32);
        if (indexOf == -1) {
            String engineName2 = getEngineName(typeAndAlgorithm2[0]);
            String intern2 = typeAndAlgorithm2[1].intern();
            ServiceKey serviceKey2 = new ServiceKey(engineName2, intern2, z);
            Service service2 = this.legacyMap.get(serviceKey2);
            if (service2 == null) {
                service2 = new Service();
                service2.type = engineName2;
                service2.algorithm = intern2;
                this.legacyMap.put(serviceKey2, service2);
            }
            service2.className = str2;
            return;
        }
        String engineName3 = getEngineName(typeAndAlgorithm2[0]);
        String str3 = typeAndAlgorithm2[1];
        String intern3 = str3.substring(0, indexOf).intern();
        String substring = str3.substring(indexOf + 1);
        while (substring.startsWith(" ")) {
            substring = substring.substring(1);
        }
        String intern4 = substring.intern();
        ServiceKey serviceKey3 = new ServiceKey(engineName3, intern3, z);
        Service service3 = this.legacyMap.get(serviceKey3);
        if (service3 == null) {
            service3 = new Service();
            service3.type = engineName3;
            service3.algorithm = intern3;
            this.legacyMap.put(serviceKey3, service3);
        }
        service3.addAttribute(intern4, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized Service getService(String str, String str2) {
        Service service;
        checkInitialized();
        ServiceKey serviceKey = previousKey;
        Object[] objArr = 0;
        if (!serviceKey.matches(str, str2)) {
            serviceKey = new ServiceKey(str, str2, false);
            previousKey = serviceKey;
        }
        if (this.serviceMap != null && (service = this.serviceMap.get(serviceKey)) != null) {
            return service;
        }
        ensureLegacyParsed();
        return this.legacyMap != null ? this.legacyMap.get(serviceKey) : null;
    }

    public synchronized Set<Service> getServices() {
        checkInitialized();
        if (this.legacyChanged || this.servicesChanged) {
            this.serviceSet = null;
        }
        if (this.serviceSet == null) {
            ensureLegacyParsed();
            Set<Service> set = new LinkedHashSet<>();
            if (this.serviceMap != null) {
                set.addAll(this.serviceMap.values());
            }
            if (this.legacyMap != null) {
                set.addAll(this.legacyMap.values());
            }
            this.serviceSet = Collections.unmodifiableSet(set);
            this.servicesChanged = false;
        }
        return this.serviceSet;
    }

    protected synchronized void putService(Service s) {
        check("putProviderProperty." + this.name);
        if (debug != null) {
            debug.println(this.name + ".putService(): " + ((Object) s));
        }
        if (s == null) {
            throw new NullPointerException();
        }
        if (s.getProvider() != this) {
            throw new IllegalArgumentException("service.getProvider() must match this Provider object");
        }
        if (this.serviceMap == null) {
            this.serviceMap = new LinkedHashMap();
        }
        boolean z = true;
        this.servicesChanged = true;
        String type = s.getType();
        String algorithm = s.getAlgorithm();
        ServiceKey key = new ServiceKey(type, algorithm, z);
        implRemoveService(this.serviceMap.get(key));
        this.serviceMap.put(key, s);
        for (String alias : s.getAliases()) {
            this.serviceMap.put(new ServiceKey(type, alias, z), s);
        }
        putPropertyStrings(s);
    }

    private void putPropertyStrings(Service s) {
        String type = s.getType();
        String algorithm = s.getAlgorithm();
        super.put(type + "." + algorithm, s.getClassName());
        for (String alias : s.getAliases()) {
            super.put(ALIAS_PREFIX + type + "." + alias, algorithm);
        }
        for (Map.Entry<UString, String> entry : s.attributes.entrySet()) {
            String key = type + "." + algorithm + " " + ((Object) entry.getKey());
            super.put(key, entry.getValue());
        }
        if (this.registered) {
            Security.increaseVersion();
        }
    }

    private void removePropertyStrings(Service s) {
        String type = s.getType();
        String algorithm = s.getAlgorithm();
        super.remove(type + "." + algorithm);
        for (String alias : s.getAliases()) {
            super.remove(ALIAS_PREFIX + type + "." + alias);
        }
        for (Map.Entry<UString, String> entry : s.attributes.entrySet()) {
            String key = type + "." + algorithm + " " + ((Object) entry.getKey());
            super.remove(key);
        }
        if (this.registered) {
            Security.increaseVersion();
        }
    }

    protected synchronized void removeService(Service s) {
        check("removeProviderProperty." + this.name);
        if (debug != null) {
            debug.println(this.name + ".removeService(): " + ((Object) s));
        }
        if (s == null) {
            throw new NullPointerException();
        }
        implRemoveService(s);
    }

    private void implRemoveService(Service s) {
        if (s == null || this.serviceMap == null) {
            return;
        }
        String type = s.getType();
        String algorithm = s.getAlgorithm();
        boolean z = false;
        ServiceKey key = new ServiceKey(type, algorithm, z);
        Service oldService = this.serviceMap.get(key);
        if (s != oldService) {
            return;
        }
        this.servicesChanged = true;
        this.serviceMap.remove(key);
        for (String alias : s.getAliases()) {
            this.serviceMap.remove(new ServiceKey(type, alias, z));
        }
        removePropertyStrings(s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class UString {
        final String lowerString;
        final String string;

        UString(String s) {
            this.string = s;
            this.lowerString = s.toLowerCase(Locale.ENGLISH);
        }

        public int hashCode() {
            return this.lowerString.hashCode();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UString)) {
                return false;
            }
            UString other = (UString) obj;
            return this.lowerString.equals(other.lowerString);
        }

        public String toString() {
            return this.string;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class EngineDescription {
        private volatile Class<?> constructorParameterClass;
        final String constructorParameterClassName;
        final String name;
        final boolean supportsParameter;

        EngineDescription(String name, boolean sp, String paramName) {
            this.name = name;
            this.supportsParameter = sp;
            this.constructorParameterClassName = paramName;
        }

        Class<?> getConstructorParameterClass() throws ClassNotFoundException {
            Class<?> clazz = this.constructorParameterClass;
            if (clazz == null) {
                Class<?> clazz2 = Class.forName(this.constructorParameterClassName);
                this.constructorParameterClass = clazz2;
                return clazz2;
            }
            return clazz;
        }
    }

    private static void addEngine(String name, boolean sp, String paramName) {
        EngineDescription ed = new EngineDescription(name, sp, paramName);
        knownEngines.put(name.toLowerCase(Locale.ENGLISH), ed);
        knownEngines.put(name, ed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getEngineName(String s) {
        EngineDescription e = knownEngines.get(s);
        if (e == null) {
            e = knownEngines.get(s.toLowerCase(Locale.ENGLISH));
        }
        return e == null ? s : e.name;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class Service {
        private static final Class<?>[] CLASS0 = new Class[0];
        private String algorithm;
        private List<String> aliases;
        private Map<UString, String> attributes;
        private String className;
        private volatile Reference<Class<?>> classRef;
        private Object constructorCache;
        private volatile Boolean hasKeyAttributes;
        private final Provider provider;
        private boolean registered;
        private Class[] supportedClasses;
        private String[] supportedFormats;
        private String type;

        private Service(Provider provider) {
            this.provider = provider;
            this.aliases = Collections.emptyList();
            this.attributes = Collections.emptyMap();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean isValid() {
            return (this.type == null || this.algorithm == null || this.className == null) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAlias(String alias) {
            if (this.aliases.isEmpty()) {
                this.aliases = new ArrayList(2);
            }
            this.aliases.add(alias);
        }

        void addAttribute(String type, String value) {
            if (this.attributes.isEmpty()) {
                this.attributes = new HashMap(8);
            }
            this.attributes.put(new UString(type), value);
        }

        public Service(Provider provider, String type, String algorithm, String className, List<String> aliases, Map<String, String> attributes) {
            if (provider == null || type == null || algorithm == null || className == null) {
                throw new NullPointerException();
            }
            this.provider = provider;
            this.type = Provider.getEngineName(type);
            this.algorithm = algorithm;
            this.className = className;
            if (aliases == null) {
                this.aliases = Collections.emptyList();
            } else {
                this.aliases = new ArrayList(aliases);
            }
            if (attributes == null) {
                this.attributes = Collections.emptyMap();
                return;
            }
            this.attributes = new HashMap();
            for (Map.Entry<String, String> entry : attributes.entrySet()) {
                this.attributes.put(new UString(entry.getKey()), entry.getValue());
            }
        }

        public final String getType() {
            return this.type;
        }

        public final String getAlgorithm() {
            return this.algorithm;
        }

        public final Provider getProvider() {
            return this.provider;
        }

        public final String getClassName() {
            return this.className;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<String> getAliases() {
            return this.aliases;
        }

        public final String getAttribute(String name) {
            if (name == null) {
                throw new NullPointerException();
            }
            return this.attributes.get(new UString(name));
        }

        public Object newInstance(Object constructorParameter) throws NoSuchAlgorithmException {
            if (!this.registered) {
                if (this.provider.getService(this.type, this.algorithm) != this) {
                    throw new NoSuchAlgorithmException("Service not registered with Provider " + this.provider.getName() + ": " + ((Object) this));
                }
                this.registered = true;
            }
            try {
                EngineDescription cap = (EngineDescription) Provider.knownEngines.get(this.type);
                if (cap == null) {
                    if (constructorParameter != null) {
                        ctrParamClz = constructorParameter.getClass();
                    }
                } else {
                    ctrParamClz = cap.constructorParameterClassName != null ? Class.forName(cap.constructorParameterClassName) : null;
                    if (constructorParameter != null) {
                        if (ctrParamClz == null) {
                            throw new InvalidParameterException("constructorParameter not used with " + this.type + " engines");
                        }
                        Class<?> argClass = constructorParameter.getClass();
                        if (!ctrParamClz.isAssignableFrom(argClass)) {
                            throw new InvalidParameterException("constructorParameter must be instanceof " + cap.constructorParameterClassName.replace('$', '.') + " for engine type " + this.type);
                        }
                    }
                }
                return newInstanceUtil(ctrParamClz, constructorParameter);
            } catch (InvocationTargetException e) {
                throw new NoSuchAlgorithmException("Error constructing implementation (algorithm: " + this.algorithm + ", provider: " + this.provider.getName() + ", class: " + this.className + ")", e.getCause());
            } catch (NoSuchAlgorithmException e2) {
                throw e2;
            } catch (Exception e3) {
                throw new NoSuchAlgorithmException("Error constructing implementation (algorithm: " + this.algorithm + ", provider: " + this.provider.getName() + ", class: " + this.className + ")", e3);
            }
        }

        private Object newInstanceOf() throws Exception {
            Constructor<?> con = getDefaultConstructor();
            return con.newInstance(Provider.EMPTY);
        }

        private Object newInstanceUtil(Class<?> ctrParamClz, Object ctorParamObj) throws Exception {
            if (ctrParamClz == null) {
                return newInstanceOf();
            }
            try {
                Constructor<?> con = getImplClass().getConstructor(ctrParamClz);
                return con.newInstance(ctorParamObj);
            } catch (NoSuchMethodException nsme) {
                if (ctorParamObj == null) {
                    try {
                        return newInstanceOf();
                    } catch (NoSuchMethodException nsme2) {
                        nsme.addSuppressed(nsme2);
                        throw nsme;
                    }
                }
                throw nsme;
            }
        }

        private Class<?> getImplClass() throws NoSuchAlgorithmException {
            try {
                Reference<Class<?>> ref = this.classRef;
                Class<?> clazz = ref == null ? null : ref.get();
                if (clazz == null) {
                    ClassLoader cl = this.provider.getClass().getClassLoader();
                    if (cl == null) {
                        clazz = Class.forName(this.className);
                    } else {
                        clazz = cl.loadClass(this.className);
                    }
                    if (!Modifier.isPublic(clazz.getModifiers())) {
                        throw new NoSuchAlgorithmException("class configured for " + this.type + " (provider: " + this.provider.getName() + ") is not public.");
                    }
                    this.classRef = new WeakReference(clazz);
                }
                return clazz;
            } catch (ClassNotFoundException e) {
                throw new NoSuchAlgorithmException("class configured for " + this.type + " (provider: " + this.provider.getName() + ") cannot be found.", e);
            }
        }

        private Constructor<?> getDefaultConstructor() throws NoSuchAlgorithmException, NoSuchMethodException {
            Object cache = this.constructorCache;
            if (cache instanceof Constructor) {
                Constructor<?> con = (Constructor) cache;
                return con;
            }
            Constructor<?> con2 = null;
            if (cache instanceof WeakReference) {
                WeakReference<?> ref = (WeakReference) cache;
                con2 = (Constructor) ref.get();
            }
            if (con2 == null) {
                Class<?> clazz = getImplClass();
                con2 = clazz.getConstructor(new Class[0]);
                this.constructorCache = clazz.getClassLoader() == null ? con2 : new WeakReference(con2);
            }
            return con2;
        }

        public boolean supportsParameter(Object parameter) {
            EngineDescription cap = (EngineDescription) Provider.knownEngines.get(this.type);
            if (cap == null) {
                return true;
            }
            if (!cap.supportsParameter) {
                throw new InvalidParameterException("supportsParameter() not used with " + this.type + " engines");
            }
            if (parameter != null && !(parameter instanceof Key)) {
                throw new InvalidParameterException("Parameter must be instanceof Key for engine " + this.type);
            }
            if (!hasKeyAttributes()) {
                return true;
            }
            if (parameter == null) {
                return false;
            }
            Key key = (Key) parameter;
            if (supportsKeyFormat(key) || supportsKeyClass(key)) {
                return true;
            }
            return false;
        }

        private boolean hasKeyAttributes() {
            Boolean b = this.hasKeyAttributes;
            if (b == null) {
                synchronized (this) {
                    b = this.hasKeyAttributes;
                    if (b == null) {
                        String s = getAttribute("SupportedKeyFormats");
                        if (s != null) {
                            this.supportedFormats = s.split("\\|");
                        }
                        String s2 = getAttribute("SupportedKeyClasses");
                        if (s2 != null) {
                            String[] classNames = s2.split("\\|");
                            List<Class<?>> classList = new ArrayList<>(classNames.length);
                            for (String className : classNames) {
                                Class<?> clazz = getKeyClass(className);
                                if (clazz != null) {
                                    classList.add(clazz);
                                }
                            }
                            this.supportedClasses = (Class[]) classList.toArray(CLASS0);
                        }
                        boolean bool = (this.supportedFormats == null && this.supportedClasses == null) ? false : true;
                        b = Boolean.valueOf(bool);
                        this.hasKeyAttributes = b;
                    }
                }
            }
            return b.booleanValue();
        }

        private Class<?> getKeyClass(String name) {
            try {
                return Class.forName(name);
            } catch (ClassNotFoundException e) {
                try {
                    ClassLoader cl = this.provider.getClass().getClassLoader();
                    if (cl != null) {
                        return cl.loadClass(name);
                    }
                    return null;
                } catch (ClassNotFoundException e2) {
                    return null;
                }
            }
        }

        private boolean supportsKeyFormat(Key key) {
            String format;
            if (this.supportedFormats == null || (format = key.getFormat()) == null) {
                return false;
            }
            for (String supportedFormat : this.supportedFormats) {
                if (format.equals(supportedFormat)) {
                    return true;
                }
            }
            return false;
        }

        private boolean supportsKeyClass(Key key) {
            if (this.supportedClasses == null) {
                return false;
            }
            Class<?> keyClass = key.getClass();
            for (Class<?> clazz : this.supportedClasses) {
                if (clazz.isAssignableFrom(keyClass)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            boolean isEmpty = this.aliases.isEmpty();
            String attrs = String.EMPTY;
            String aString = isEmpty ? String.EMPTY : "\r\n  aliases: " + this.aliases.toString();
            if (!this.attributes.isEmpty()) {
                attrs = "\r\n  attributes: " + this.attributes.toString();
            }
            return this.provider.getName() + ": " + this.type + "." + this.algorithm + " -> " + this.className + aString + attrs + "\r\n";
        }
    }

    public void setRegistered() {
        this.registered = true;
    }

    public void setUnregistered() {
        this.registered = false;
    }

    public boolean isRegistered() {
        return this.registered;
    }

    public synchronized void warmUpServiceProvision() {
        checkInitialized();
        ensureLegacyParsed();
        getServices();
    }
}
