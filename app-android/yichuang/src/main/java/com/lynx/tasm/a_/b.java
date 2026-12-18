package com.lynx.tasm.a_;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: NullableConcurrentHashMap.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b<K, V> extends ConcurrentHashMap<K, V> {
    private static final Object a = new Object();

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        if (k == null) {
            k = (K) a;
        }
        if (v == null) {
            v = (V) a;
        }
        V v2 = (V) super.put(k, v);
        if (v2 == a) {
            return null;
        }
        return v2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null) {
            return;
        }
        Iterator<Map.Entry<K, V>> it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        if (obj == null) {
            obj = a;
        }
        V v = (V) super.get(obj);
        if (v == a) {
            return null;
        }
        return v;
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return new Set<Map.Entry<K, V>>(this, super.entrySet()) { // from class: com.lynx.tasm.a_.b.1
            final /* synthetic */ Set a;
            final /* synthetic */ b b;

            {
                Set set = (Set) ZeusTransformUtils.wrapperContextForParams(r4, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.b = this;
                this.a = set;
            }

            @Override // java.util.Set, java.util.Collection
            public /* synthetic */ boolean add(Object obj) {
                return a((Map.Entry) ZeusTransformUtils.preCheckCast(obj, Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // java.util.Set, java.util.Collection
            public int size() {
                return this.a.size();
            }

            @Override // java.util.Set, java.util.Collection
            public boolean isEmpty() {
                return this.a.isEmpty();
            }

            @Override // java.util.Set, java.util.Collection
            public boolean contains(Object obj) {
                Set set = this.a;
                if (obj == null) {
                    obj = b.a;
                }
                return set.contains(obj);
            }

            @Override // java.util.Set, java.util.Collection, java.lang.Iterable
            public Iterator<Map.Entry<K, V>> iterator() {
                return new Iterator<Map.Entry<K, V>>(this, this.a.iterator()) { // from class: com.lynx.tasm.a_.b.1.1
                    final /* synthetic */ Iterator a;
                    final /* synthetic */ AnonymousClass1 b;

                    {
                        Iterator it = (Iterator) ZeusTransformUtils.wrapperContextForParams(r4, Iterator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        this.b = this;
                        this.a = it;
                    }

                    @Override // java.util.Iterator
                    public boolean hasNext() {
                        return this.a.hasNext();
                    }

                    @Override // java.util.Iterator
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Map.Entry<K, V> next() {
                        return new Map.Entry<K, V>(this, (Map.Entry) ZeusTransformUtils.preCheckCast(this.a.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) { // from class: com.lynx.tasm.a_.b.1.1.1
                            final /* synthetic */ Map.Entry a;
                            final /* synthetic */ C01481 b;

                            {
                                Map.Entry entry = (Map.Entry) ZeusTransformUtils.wrapperContextForParams(r4, Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                this.b = this;
                                this.a = entry;
                            }

                            @Override // java.util.Map.Entry
                            public K getKey() {
                                K k = (K) this.a.getKey();
                                if (k == b.a) {
                                    return null;
                                }
                                return k;
                            }

                            @Override // java.util.Map.Entry
                            public V getValue() {
                                V v = (V) this.a.getValue();
                                if (v == b.a) {
                                    return null;
                                }
                                return v;
                            }

                            @Override // java.util.Map.Entry
                            public V setValue(V v) {
                                Map.Entry entry = this.a;
                                if (v == null) {
                                    v = (V) b.a;
                                }
                                return (V) entry.setValue(v);
                            }
                        };
                    }
                };
            }

            @Override // java.util.Set, java.util.Collection
            public Object[] toArray() {
                Object[] array = this.a.toArray();
                for (int i = 0; i < array.length; i++) {
                    if (array[i] == b.a) {
                        array[i] = null;
                    }
                }
                return array;
            }

            @Override // java.util.Set, java.util.Collection
            public <T> T[] toArray(T[] tArr) {
                return (T[]) this.a.toArray(tArr);
            }

            public boolean a(Map.Entry<K, V> entry) {
                return this.a.add((Map.Entry) ZeusTransformUtils.wrapperContextForParams(entry, Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // java.util.Set, java.util.Collection
            public boolean remove(Object obj) {
                return this.a.remove(obj);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean containsAll(Collection<?> collection) {
                return this.a.containsAll((Collection) ZeusTransformUtils.wrapperContextForParams(collection, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // java.util.Set, java.util.Collection
            public boolean addAll(Collection<? extends Map.Entry<K, V>> collection) {
                return this.a.addAll((Collection) ZeusTransformUtils.wrapperContextForParams(collection, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // java.util.Set, java.util.Collection
            public boolean retainAll(Collection<?> collection) {
                return this.a.retainAll((Collection) ZeusTransformUtils.wrapperContextForParams(collection, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // java.util.Set, java.util.Collection
            public boolean removeAll(Collection<?> collection) {
                return this.a.retainAll((Collection) ZeusTransformUtils.wrapperContextForParams(collection, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // java.util.Set, java.util.Collection
            public void clear() {
                this.a.clear();
            }
        };
    }
}
