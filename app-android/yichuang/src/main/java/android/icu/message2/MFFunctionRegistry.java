package android.icu.message2;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class MFFunctionRegistry {
    private final Map<Class<?>, String> classToFormatter;
    private final Map<String, FormatterFactory> formattersMap;
    private final Map<String, SelectorFactory> selectorsMap;

    private MFFunctionRegistry(Builder builder) {
        this.formattersMap = new HashMap(builder.formattersMap);
        this.selectorsMap = new HashMap(builder.selectorsMap);
        this.classToFormatter = new HashMap(builder.classToFormatter);
    }

    @Deprecated
    public static Builder builder() {
        return new Builder();
    }

    @Deprecated
    public FormatterFactory getFormatter(String formatterName) {
        return this.formattersMap.get(formatterName);
    }

    @Deprecated
    public Set<String> getFormatterNames() {
        return this.formattersMap.keySet();
    }

    @Deprecated
    public String getDefaultFormatterNameForType(Class<?> clazz) {
        String result = this.classToFormatter.get(clazz);
        if (result != null) {
            return result;
        }
        for (Map.Entry<Class<?>, String> e : this.classToFormatter.entrySet()) {
            if (e.getKey().isAssignableFrom(clazz)) {
                return e.getValue();
            }
        }
        return null;
    }

    @Deprecated
    public Set<Class<?>> getDefaultFormatterTypes() {
        return this.classToFormatter.keySet();
    }

    @Deprecated
    public SelectorFactory getSelector(String selectorName) {
        return this.selectorsMap.get(selectorName);
    }

    @Deprecated
    public Set<String> getSelectorNames() {
        return this.selectorsMap.keySet();
    }

    @Deprecated
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class Builder {
        private final Map<Class<?>, String> classToFormatter;
        private final Map<String, FormatterFactory> formattersMap;
        private final Map<String, SelectorFactory> selectorsMap;

        private Builder() {
            this.formattersMap = new HashMap();
            this.selectorsMap = new HashMap();
            this.classToFormatter = new HashMap();
        }

        @Deprecated
        public Builder addAll(MFFunctionRegistry functionRegistry) {
            this.formattersMap.putAll(functionRegistry.formattersMap);
            this.selectorsMap.putAll(functionRegistry.selectorsMap);
            this.classToFormatter.putAll(functionRegistry.classToFormatter);
            return this;
        }

        @Deprecated
        public Builder setFormatter(String formatterName, FormatterFactory formatterFactory) {
            this.formattersMap.put(formatterName, formatterFactory);
            return this;
        }

        @Deprecated
        public Builder removeFormatter(String formatterName) {
            this.formattersMap.remove(formatterName);
            return this;
        }

        @Deprecated
        public Builder clearFormatters() {
            this.formattersMap.clear();
            return this;
        }

        @Deprecated
        public Builder setDefaultFormatterNameForType(Class<?> clazz, String formatterName) {
            this.classToFormatter.put(clazz, formatterName);
            return this;
        }

        @Deprecated
        public Builder removeDefaultFormatterNameForType(Class<?> clazz) {
            this.classToFormatter.remove(clazz);
            return this;
        }

        @Deprecated
        public Builder clearDefaultFormatterNames() {
            this.classToFormatter.clear();
            return this;
        }

        @Deprecated
        public Builder setSelector(String selectorName, SelectorFactory selectorFactory) {
            this.selectorsMap.put(selectorName, selectorFactory);
            return this;
        }

        @Deprecated
        public Builder removeSelector(String selectorName) {
            this.selectorsMap.remove(selectorName);
            return this;
        }

        @Deprecated
        public Builder clearSelectors() {
            this.selectorsMap.clear();
            return this;
        }

        @Deprecated
        public MFFunctionRegistry build() {
            return new MFFunctionRegistry(this);
        }
    }
}
