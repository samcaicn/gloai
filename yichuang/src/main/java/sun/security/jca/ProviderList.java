package sun.security.jca;

import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.security.Security;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import sun.security.util.Debug;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class ProviderList {
    private volatile boolean allLoaded;
    private final ProviderConfig[] configs;
    private final List<Provider> userList;
    static final Debug debug = Debug.getInstance("jca", "ProviderList");
    private static final ProviderConfig[] PC0 = new ProviderConfig[0];
    private static final Provider[] P0 = new Provider[0];
    static final ProviderList EMPTY = new ProviderList(PC0, true);
    private static final Provider EMPTY_PROVIDER = new Provider("##Empty##", 1.0d, "initialization in progress") { // from class: sun.security.jca.ProviderList.1
        private static final long serialVersionUID = 1151354171352296389L;

        @Override // java.security.Provider
        public Provider.Service getService(String type, String algorithm) {
            return null;
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ProviderList fromSecurityProperties() {
        return (ProviderList) AccessController.doPrivileged(new PrivilegedAction<ProviderList>() { // from class: sun.security.jca.ProviderList.2
            @Override // java.security.PrivilegedAction
            public ProviderList run() {
                return new ProviderList();
            }
        });
    }

    public static ProviderList add(ProviderList providerList, Provider p) {
        return insertAt(providerList, p, -1);
    }

    public static ProviderList insertAt(ProviderList providerList, Provider p, int position) {
        if (providerList.getProvider(p.getName()) != null) {
            return providerList;
        }
        List<ProviderConfig> list = new ArrayList<>(Arrays.asList(providerList.configs));
        int n = list.size();
        if (position < 0 || position > n) {
            position = n;
        }
        list.add(position, new ProviderConfig(p));
        return new ProviderList((ProviderConfig[]) list.toArray(PC0), true);
    }

    public static ProviderList remove(ProviderList providerList, String name) {
        if (providerList.getProvider(name) == null) {
            return providerList;
        }
        ProviderConfig[] configs = new ProviderConfig[providerList.size() - 1];
        int j = 0;
        for (ProviderConfig config : providerList.configs) {
            if (!config.getProvider().getName().equals(name)) {
                configs[j] = config;
                j++;
            }
        }
        return new ProviderList(configs, true);
    }

    public static ProviderList newList(Provider... providers) {
        ProviderConfig[] configs = new ProviderConfig[providers.length];
        for (int i = 0; i < providers.length; i++) {
            configs[i] = new ProviderConfig(providers[i]);
        }
        return new ProviderList(configs, true);
    }

    private ProviderList(ProviderConfig[] configs, boolean allLoaded) {
        this.userList = new AbstractList<Provider>() { // from class: sun.security.jca.ProviderList.3
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return ProviderList.this.configs.length;
            }

            @Override // java.util.AbstractList, java.util.List
            public Provider get(int index) {
                return ProviderList.this.getProvider(index);
            }
        };
        this.configs = configs;
        this.allLoaded = allLoaded;
    }

    private ProviderList() {
        ProviderConfig config;
        this.userList = new AbstractList<Provider>() { // from class: sun.security.jca.ProviderList.3
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return ProviderList.this.configs.length;
            }

            @Override // java.util.AbstractList, java.util.List
            public Provider get(int index) {
                return ProviderList.this.getProvider(index);
            }
        };
        List<ProviderConfig> configList = new ArrayList<>();
        int i = 1;
        while (true) {
            String entry = Security.getProperty("security.provider." + i);
            if (entry == null) {
                break;
            }
            String entry2 = entry.trim();
            if (entry2.length() == 0) {
                System.err.println("invalid entry for security.provider." + i);
                break;
            }
            int k = entry2.indexOf(32);
            if (k == -1) {
                config = new ProviderConfig(entry2);
            } else {
                String className = entry2.substring(0, k);
                String argument = entry2.substring(k + 1).trim();
                config = new ProviderConfig(className, argument);
            }
            if (!configList.contains(config)) {
                configList.add(config);
            }
            i++;
        }
        this.configs = (ProviderConfig[]) configList.toArray(PC0);
        if (debug != null) {
            debug.println("provider configuration: " + ((Object) configList));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ProviderList getJarList(String[] jarClassNames) {
        List<ProviderConfig> newConfigs = new ArrayList<>();
        for (String className : jarClassNames) {
            ProviderConfig newConfig = new ProviderConfig(className);
            ProviderConfig[] providerConfigArr = this.configs;
            int length = providerConfigArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    ProviderConfig config = providerConfigArr[i];
                    if (!config.equals(newConfig)) {
                        i++;
                    } else {
                        newConfig = config;
                        break;
                    }
                }
            }
            newConfigs.add(newConfig);
        }
        ProviderConfig[] configArray = (ProviderConfig[]) newConfigs.toArray(PC0);
        return new ProviderList(configArray, false);
    }

    public int size() {
        return this.configs.length;
    }

    Provider getProvider(int index) {
        Provider p = this.configs[index].getProvider();
        return p != null ? p : EMPTY_PROVIDER;
    }

    public List<Provider> providers() {
        return this.userList;
    }

    private ProviderConfig getProviderConfig(String name) {
        int index = getIndex(name);
        if (index != -1) {
            return this.configs[index];
        }
        return null;
    }

    public Provider getProvider(String name) {
        ProviderConfig config = getProviderConfig(name);
        if (config == null) {
            return null;
        }
        return config.getProvider();
    }

    public int getIndex(String name) {
        for (int i = 0; i < this.configs.length; i++) {
            Provider p = getProvider(i);
            if (p.getName().equals(name)) {
                return i;
            }
        }
        return -1;
    }

    private int loadAll() {
        if (this.allLoaded) {
            return this.configs.length;
        }
        if (debug != null) {
            debug.println("Loading all providers");
            new Exception("Call trace").printStackTrace();
        }
        int n = 0;
        for (int i = 0; i < this.configs.length; i++) {
            Provider p = this.configs[i].getProvider();
            if (p != null) {
                n++;
            }
        }
        if (n == this.configs.length) {
            this.allLoaded = true;
        }
        return n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ProviderList removeInvalid() {
        int n = loadAll();
        if (n == this.configs.length) {
            return this;
        }
        ProviderConfig[] newConfigs = new ProviderConfig[n];
        int j = 0;
        for (int i = 0; i < this.configs.length; i++) {
            ProviderConfig config = this.configs[i];
            if (config.isLoaded()) {
                newConfigs[j] = config;
                j++;
            }
        }
        return new ProviderList(newConfigs, true);
    }

    public Provider[] toArray() {
        return (Provider[]) providers().toArray(P0);
    }

    public String toString() {
        return Arrays.asList(this.configs).toString();
    }

    public Provider.Service getService(String type, String name) {
        for (int i = 0; i < this.configs.length; i++) {
            Provider p = getProvider(i);
            Provider.Service s = p.getService(type, name);
            if (s != null) {
                return s;
            }
        }
        return null;
    }

    public List<Provider.Service> getServices(String type, String algorithm) {
        return new ServiceList(type, algorithm);
    }

    @Deprecated
    public List<Provider.Service> getServices(String type, List<String> algorithms) {
        List<ServiceId> ids = new ArrayList<>();
        for (String alg : algorithms) {
            ids.add(new ServiceId(type, alg));
        }
        return getServices(ids);
    }

    public List<Provider.Service> getServices(List<ServiceId> ids) {
        return new ServiceList(ids);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public final class ServiceList extends AbstractList<Provider.Service> {
        private final String algorithm;
        private Provider.Service firstService;
        private final List<ServiceId> ids;
        private int providerIndex;
        private List<Provider.Service> services;
        private final String type;

        ServiceList(String type, String algorithm) {
            this.type = type;
            this.algorithm = algorithm;
            this.ids = null;
        }

        ServiceList(List<ServiceId> ids) {
            this.type = null;
            this.algorithm = null;
            this.ids = ids;
        }

        private void addService(Provider.Service s) {
            if (this.firstService == null) {
                this.firstService = s;
                return;
            }
            if (this.services == null) {
                this.services = new ArrayList(4);
                this.services.add(this.firstService);
            }
            this.services.add(s);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Provider.Service tryGet(int index) {
            while (true) {
                if (index == 0 && this.firstService != null) {
                    return this.firstService;
                }
                if (this.services != null && this.services.size() > index) {
                    return this.services.get(index);
                }
                if (this.providerIndex >= ProviderList.this.configs.length) {
                    return null;
                }
                ProviderList providerList = ProviderList.this;
                int i = this.providerIndex;
                this.providerIndex = i + 1;
                Provider p = providerList.getProvider(i);
                if (this.type != null) {
                    Provider.Service s = p.getService(this.type, this.algorithm);
                    if (s != null) {
                        addService(s);
                    }
                } else {
                    for (ServiceId id : this.ids) {
                        Provider.Service s2 = p.getService(id.type, id.algorithm);
                        if (s2 != null) {
                            addService(s2);
                        }
                    }
                }
            }
        }

        @Override // java.util.AbstractList, java.util.List
        public Provider.Service get(int index) {
            Provider.Service s = tryGet(index);
            if (s == null) {
                throw new IndexOutOfBoundsException();
            }
            return s;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            int n;
            if (this.services != null) {
                n = this.services.size();
            } else {
                n = this.firstService != null ? 1 : 0;
            }
            while (tryGet(n) != null) {
                n++;
            }
            return n;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return tryGet(0) == null;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Provider.Service> iterator() {
            return new Iterator<Provider.Service>() { // from class: sun.security.jca.ProviderList.ServiceList.1
                int index;

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return ServiceList.this.tryGet(this.index) != null;
                }

                @Override // java.util.Iterator
                public Provider.Service next() {
                    Provider.Service s = ServiceList.this.tryGet(this.index);
                    if (s == null) {
                        throw new NoSuchElementException();
                    }
                    this.index++;
                    return s;
                }

                @Override // java.util.Iterator
                public void remove() {
                    throw new UnsupportedOperationException();
                }
            };
        }
    }
}
