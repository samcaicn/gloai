package android.icu.util;

import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class LocalePriorityList implements Iterable<ULocale> {
    private final Map<ULocale, Double> languagesAndWeights;
    private static final Double D1 = Double.valueOf(1.0d);
    private static final Pattern languageSplitter = Pattern.compile("\\s*,\\s*");
    private static final Pattern weightSplitter = Pattern.compile("\\s*(\\S*)\\s*;\\s*q\\s*=\\s*(\\S*)");
    private static Comparator<Double> myDescendingDouble = new Comparator<Double>() { // from class: android.icu.util.LocalePriorityList.1
        @Override // java.util.Comparator
        public int compare(Double o1, Double o2) {
            int result = o1.compareTo(o2);
            if (result > 0) {
                return -1;
            }
            return result < 0 ? 1 : 0;
        }
    };

    public static Builder add(ULocale... locales) {
        return new Builder().add(locales);
    }

    public static Builder add(ULocale locale, double weight) {
        return new Builder().add(locale, weight);
    }

    public static Builder add(LocalePriorityList list) {
        return new Builder();
    }

    public static Builder add(String acceptLanguageString) {
        return new Builder().add(acceptLanguageString);
    }

    public Double getWeight(ULocale locale) {
        return this.languagesAndWeights.get(locale);
    }

    public Set<ULocale> getULocales() {
        return this.languagesAndWeights.keySet();
    }

    public String toString() {
        StringBuilder result = new StringBuilder();
        for (Map.Entry<ULocale, Double> entry : this.languagesAndWeights.entrySet()) {
            ULocale language = entry.getKey();
            double weight = entry.getValue().doubleValue();
            if (result.length() != 0) {
                result.append(", ");
            }
            result.append(language);
            if (weight != 1.0d) {
                result.append(";q=").append(weight);
            }
        }
        return result.toString();
    }

    @Override // java.lang.Iterable
    public Iterator<ULocale> iterator() {
        return this.languagesAndWeights.keySet().iterator();
    }

    public boolean equals(Object o) {
        if (o == null) {
            return false;
        }
        if (this == o) {
            return true;
        }
        try {
            LocalePriorityList that = (LocalePriorityList) o;
            return this.languagesAndWeights.equals(that.languagesAndWeights);
        } catch (RuntimeException e) {
            return false;
        }
    }

    public int hashCode() {
        return this.languagesAndWeights.hashCode();
    }

    private LocalePriorityList(Map<ULocale, Double> languageToWeight) {
        this.languagesAndWeights = languageToWeight;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class Builder {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private LocalePriorityList built;
        private boolean hasWeights;
        private Map<ULocale, Double> languageToWeight;

        private Builder() {
            this.hasWeights = false;
            this.languageToWeight = new LinkedHashMap();
        }

        private Builder(LocalePriorityList list) {
            this.hasWeights = false;
            this.built = list;
            for (Double value : list.languagesAndWeights.values()) {
                double weight = value.doubleValue();
                if (weight != 1.0d) {
                    this.hasWeights = true;
                    return;
                }
            }
        }

        public LocalePriorityList build() {
            return build(false);
        }

        public LocalePriorityList build(boolean preserveWeights) {
            Map<ULocale, Double> temp;
            if (this.built != null) {
                return this.built;
            }
            if (this.hasWeights) {
                TreeMap<Double, List<ULocale>> weightToLanguages = new TreeMap<>((Comparator<? super Double>) LocalePriorityList.myDescendingDouble);
                for (Map.Entry<ULocale, Double> entry : this.languageToWeight.entrySet()) {
                    ULocale lang = entry.getKey();
                    Double weight = entry.getValue();
                    List<ULocale> s = weightToLanguages.get(weight);
                    if (s == null) {
                        List<ULocale> linkedList = new LinkedList<>();
                        s = linkedList;
                        weightToLanguages.put(weight, linkedList);
                    }
                    s.add(lang);
                }
                if (weightToLanguages.size() <= 1) {
                    temp = this.languageToWeight;
                    if (weightToLanguages.isEmpty() || weightToLanguages.firstKey().doubleValue() == 1.0d) {
                        this.hasWeights = false;
                    }
                } else {
                    temp = new LinkedHashMap<>();
                    for (Map.Entry<Double, List<ULocale>> langEntry : weightToLanguages.entrySet()) {
                        Double weight2 = preserveWeights ? langEntry.getKey() : LocalePriorityList.D1;
                        for (ULocale lang2 : langEntry.getValue()) {
                            temp.put(lang2, weight2);
                        }
                    }
                }
            } else {
                temp = this.languageToWeight;
            }
            this.languageToWeight = null;
            LocalePriorityList localePriorityList = new LocalePriorityList(Collections.unmodifiableMap(temp));
            this.built = localePriorityList;
            return localePriorityList;
        }

        public Builder add(LocalePriorityList list) {
            for (Map.Entry<ULocale, Double> entry : list.languagesAndWeights.entrySet()) {
                add(entry.getKey(), entry.getValue().doubleValue());
            }
            return this;
        }

        public Builder add(ULocale locale) {
            return add(locale, 1.0d);
        }

        public Builder add(ULocale... locales) {
            for (ULocale languageCode : locales) {
                add(languageCode, 1.0d);
            }
            return this;
        }

        public Builder add(ULocale locale, double weight) {
            Double value;
            if (this.languageToWeight == null) {
                this.languageToWeight = new LinkedHashMap(this.built.languagesAndWeights);
                this.built = null;
            }
            if (this.languageToWeight.containsKey(locale)) {
                this.languageToWeight.remove(locale);
            }
            if (weight <= 0.0d) {
                return this;
            }
            if (weight >= 1.0d) {
                value = LocalePriorityList.D1;
            } else {
                value = Double.valueOf(weight);
                this.hasWeights = true;
            }
            this.languageToWeight.put(locale, value);
            return this;
        }

        public Builder add(String acceptLanguageList) {
            String[] items = LocalePriorityList.languageSplitter.split(acceptLanguageList.trim());
            Matcher itemMatcher = LocalePriorityList.weightSplitter.matcher("");
            for (String item : items) {
                if (itemMatcher.reset(item).matches()) {
                    ULocale language = new ULocale(itemMatcher.group(1));
                    double weight = Double.parseDouble(itemMatcher.group(2));
                    if (0.0d > weight || weight > 1.0d) {
                        throw new IllegalArgumentException("Illegal weight, must be 0..1: " + weight);
                    }
                    add(language, weight);
                } else if (item.length() != 0) {
                    add(new ULocale(item));
                }
            }
            return this;
        }
    }
}
