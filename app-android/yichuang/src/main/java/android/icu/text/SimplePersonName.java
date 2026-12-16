package android.icu.text;

import android.icu.impl.locale.LanguageTag;
import android.icu.impl.number.Padder;
import android.icu.text.PersonName;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.TreeSet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class SimplePersonName implements PersonName {
    private final Map<String, String> fieldValues;
    private final Locale nameLocale;
    private final PersonName.PreferredOrder preferredOrder;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class Builder {
        private Map<String, String> fieldValues;
        private Locale locale;
        private PersonName.PreferredOrder preferredOrder;

        public Builder setLocale(Locale locale) {
            this.locale = locale;
            return this;
        }

        public Builder setPreferredOrder(PersonName.PreferredOrder preferredOrder) {
            this.preferredOrder = preferredOrder;
            return this;
        }

        public Builder addField(PersonName.NameField field, Collection<PersonName.FieldModifier> modifiers, String value) {
            Set<String> modifierNames = new TreeSet<>();
            if (modifiers != null) {
                for (PersonName.FieldModifier modifier : modifiers) {
                    modifierNames.add(modifier.toString());
                }
            }
            StringBuilder fieldName = new StringBuilder();
            fieldName.append(field.toString());
            for (String modifierName : modifierNames) {
                fieldName.append(LanguageTag.SEP);
                fieldName.append(modifierName);
            }
            this.fieldValues.put(fieldName.toString(), value);
            return this;
        }

        public SimplePersonName build() {
            if (this.fieldValues.get("surname") == null) {
                String surnamePrefix = this.fieldValues.get("surname-prefix");
                String surnameCore = this.fieldValues.get("surname-core");
                if (surnamePrefix != null && surnameCore != null) {
                    this.fieldValues.put("surname", surnamePrefix + Padder.FALLBACK_PADDING_STRING + surnameCore);
                } else if (surnamePrefix != null) {
                    this.fieldValues.put("surname", surnamePrefix);
                } else if (surnameCore != null) {
                    this.fieldValues.put("surname", surnameCore);
                }
            }
            return new SimplePersonName(this.locale, this.preferredOrder, this.fieldValues);
        }

        private Builder() {
            this.locale = null;
            this.preferredOrder = PersonName.PreferredOrder.DEFAULT;
            this.fieldValues = new HashMap();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    private SimplePersonName(Locale nameLocale, PersonName.PreferredOrder preferredOrder, Map<String, String> fieldValues) {
        this.nameLocale = nameLocale;
        this.preferredOrder = preferredOrder;
        this.fieldValues = new HashMap(fieldValues);
    }

    @Override // android.icu.text.PersonName
    public Locale getNameLocale() {
        return this.nameLocale;
    }

    @Override // android.icu.text.PersonName
    public PersonName.PreferredOrder getPreferredOrder() {
        return this.preferredOrder;
    }

    @Override // android.icu.text.PersonName
    public String getFieldValue(PersonName.NameField nameField, Set<PersonName.FieldModifier> modifiers) {
        String fieldName = nameField.toString();
        String result = this.fieldValues.get(makeModifiedFieldName(nameField, modifiers));
        if (result != null) {
            modifiers.clear();
            return result;
        }
        String result2 = this.fieldValues.get(fieldName);
        if (result2 == null) {
            return null;
        }
        if (modifiers.size() == 1) {
            return result2;
        }
        String winningKey = fieldName;
        int winningScore = 0;
        for (String key : this.fieldValues.keySet()) {
            if (key.startsWith(fieldName)) {
                Set<PersonName.FieldModifier> keyModifiers = makeModifiersFromName(key);
                if (modifiers.containsAll(keyModifiers) && (keyModifiers.size() > winningScore || (keyModifiers.size() == winningScore && key.compareTo(winningKey) < 0))) {
                    winningKey = key;
                    winningScore = keyModifiers.size();
                }
            }
        }
        String result3 = this.fieldValues.get(winningKey);
        modifiers.removeAll(makeModifiersFromName(winningKey));
        return result3;
    }

    @Deprecated
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (String key : this.fieldValues.keySet()) {
            if (sb.length() > 0) {
                sb.append(",");
            }
            sb.append(key + "=" + this.fieldValues.get(key));
        }
        sb.append(",locale=" + this.nameLocale);
        return sb.toString();
    }

    private static String makeModifiedFieldName(PersonName.NameField fieldName, Collection<PersonName.FieldModifier> modifiers) {
        StringBuilder result = new StringBuilder();
        result.append(fieldName);
        TreeSet<String> sortedModifierNames = new TreeSet<>();
        for (PersonName.FieldModifier modifier : modifiers) {
            sortedModifierNames.add(modifier.toString());
        }
        Iterator<String> it = sortedModifierNames.iterator();
        while (it.hasNext()) {
            String modifierName = it.next();
            result.append(LanguageTag.SEP);
            result.append(modifierName);
        }
        return result.toString();
    }

    private static Set<PersonName.FieldModifier> makeModifiersFromName(String modifiedName) {
        StringTokenizer tok = new StringTokenizer(modifiedName, LanguageTag.SEP);
        Set<PersonName.FieldModifier> result = new HashSet<>();
        tok.nextToken();
        while (tok.hasMoreTokens()) {
            result.add(PersonName.FieldModifier.forString(tok.nextToken()));
        }
        return result;
    }
}
