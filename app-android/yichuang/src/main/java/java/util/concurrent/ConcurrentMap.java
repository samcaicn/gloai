package java.util.concurrent;

import android.R;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface ConcurrentMap<K, V> extends Map<K, V> {
    @Override // java.util.Map
    V putIfAbsent(K k, V v);

    @Override // java.util.Map
    boolean remove(Object obj, Object obj2);

    @Override // java.util.Map
    V replace(K k, V v);

    @Override // java.util.Map
    boolean replace(K k, V v, V v2);

    @Override // java.util.Map
    default V getOrDefault(Object key, V defaultValue) {
        V v = get(key);
        return v != null ? v : defaultValue;
    }

    @Override // java.util.Map
    default void forEach(BiConsumer<? super K, ? super V> action) {
        Objects.requireNonNull(action);
        for (Map.Entry<K, V> entry : entrySet()) {
            try {
                K k = entry.getKey();
                V v = entry.getValue();
                action.accept(k, v);
            } catch (IllegalStateException e) {
            }
        }
    }

    @Override // java.util.Map
    default void replaceAll(final BiFunction<? super K, ? super V, ? extends V> function) {
        Objects.requireNonNull(function);
        forEach(new BiConsumer() { // from class: java.util.concurrent.ConcurrentMap$$ExternalSyntheticLambda0
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ConcurrentMap.this.lambda$replaceAll$0(function, obj, obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* synthetic */ default void lambda$replaceAll$0(BiFunction function, Object k, Object v) {
        while (!replace(k, v, function.apply(k, v))) {
            Object obj = get(k);
            v = obj;
            if (obj == null) {
                return;
            }
        }
    }

    @Override // java.util.Map
    default V computeIfAbsent(K key, Function<? super K, ? extends V> mappingFunction) {
        V newValue;
        Objects.requireNonNull(mappingFunction);
        V v = get(key);
        V oldValue = v;
        if (v == null && (newValue = mappingFunction.apply(key)) != null) {
            V putIfAbsent = putIfAbsent(key, newValue);
            oldValue = putIfAbsent;
            if (putIfAbsent == null) {
                return newValue;
            }
        }
        return oldValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    default V computeIfPresent(K k, BiFunction<? super K, ? super V, ? extends V> biFunction) {
        V apply;
        Objects.requireNonNull(biFunction);
        while (true) {
            R.bool boolVar = (Object) get(k);
            if (boolVar != 0) {
                apply = biFunction.apply(k, boolVar);
                if (apply == null) {
                    if (remove(k, boolVar)) {
                        break;
                    }
                } else if (replace(k, boolVar, apply)) {
                    break;
                }
            } else {
                return null;
            }
        }
        return apply;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    default V compute(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction) {
        V newValue;
        Object putIfAbsent;
        while (true) {
            Object obj = get(key);
            do {
                newValue = remappingFunction.apply(key, obj);
                if (newValue != null) {
                    if (obj != null) {
                        if (replace(key, obj, newValue)) {
                            return newValue;
                        }
                    } else {
                        putIfAbsent = putIfAbsent(key, newValue);
                        obj = putIfAbsent;
                    }
                } else if (obj == null || remove(key, obj)) {
                    return null;
                }
            } while (putIfAbsent != null);
            return newValue;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    default V merge(K key, V value, BiFunction<? super V, ? super V, ? extends V> remappingFunction) {
        Objects.requireNonNull(remappingFunction);
        Objects.requireNonNull(value);
        while (true) {
            Object obj = get(key);
            while (obj == null) {
                Object putIfAbsent = putIfAbsent(key, value);
                obj = putIfAbsent;
                if (putIfAbsent == null) {
                    return value;
                }
            }
            V newValue = remappingFunction.apply(obj, value);
            if (newValue != null) {
                if (replace(key, obj, newValue)) {
                    return newValue;
                }
            } else if (remove(key, obj)) {
                return null;
            }
        }
    }
}
