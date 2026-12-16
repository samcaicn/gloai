package android.icu.impl.personname;

import android.icu.impl.locale.LanguageTag;
import android.icu.impl.personname.FieldModifierImpl;
import android.icu.text.PersonName;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
class PersonNamePattern {
    private Element[] patternElements;
    private String patternText;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public interface Element {
        String format(PersonName personName);

        boolean isLiteral();

        boolean isPopulated(PersonName personName);
    }

    public static PersonNamePattern[] makePatterns(String[] patternText, PersonNameFormatterImpl formatterImpl) {
        PersonNamePattern[] result = new PersonNamePattern[patternText.length];
        for (int i = 0; i < patternText.length; i++) {
            result[i] = new PersonNamePattern(patternText[i], formatterImpl);
        }
        return result;
    }

    public String toString() {
        return this.patternText;
    }

    private PersonNamePattern(String patternText, PersonNameFormatterImpl formatterImpl) {
        this.patternText = patternText;
        List<Element> elements = new ArrayList<>();
        boolean inField = false;
        boolean inEscape = false;
        StringBuilder workingString = new StringBuilder();
        for (int i = 0; i < patternText.length(); i++) {
            char c = patternText.charAt(i);
            if (inEscape) {
                workingString.append(c);
                inEscape = false;
            } else {
                switch (c) {
                    case '\\':
                        inEscape = true;
                        break;
                    case '{':
                        if (!inField) {
                            if (workingString.length() > 0) {
                                elements.add(new LiteralText(workingString.toString()));
                                workingString = new StringBuilder();
                            }
                            inField = true;
                            break;
                        } else {
                            throw new IllegalArgumentException("Nested braces are not allowed in name patterns");
                        }
                    case '}':
                        if (inField) {
                            if (workingString.length() > 0) {
                                elements.add(new NameFieldImpl(workingString.toString(), formatterImpl));
                                workingString = new StringBuilder();
                                inField = false;
                                break;
                            } else {
                                throw new IllegalArgumentException("No field name inside braces");
                            }
                        } else {
                            throw new IllegalArgumentException("Unmatched closing brace in literal text");
                        }
                    default:
                        workingString.append(c);
                        break;
                }
            }
        }
        int i2 = workingString.length();
        if (i2 > 0) {
            elements.add(new LiteralText(workingString.toString()));
        }
        this.patternElements = (Element[]) elements.toArray(new Element[0]);
    }

    public String format(PersonName name) {
        StringBuilder result = new StringBuilder();
        boolean seenLeadingField = false;
        boolean seenEmptyLeadingField = false;
        boolean seenEmptyField = false;
        StringBuilder textBefore = new StringBuilder();
        StringBuilder textAfter = new StringBuilder();
        PersonName name2 = hackNameForEmptyFields(name);
        for (Element element : this.patternElements) {
            if (element.isLiteral()) {
                if (!seenEmptyLeadingField) {
                    if (seenEmptyField) {
                        textAfter.append(element.format(name2));
                    } else {
                        textBefore.append(element.format(name2));
                    }
                }
            } else {
                String fieldText = element.format(name2);
                if (fieldText == null || fieldText.isEmpty()) {
                    if (!seenLeadingField) {
                        seenEmptyLeadingField = true;
                        textBefore.setLength(0);
                    } else {
                        seenEmptyField = true;
                        textAfter.setLength(0);
                    }
                } else {
                    seenLeadingField = true;
                    seenEmptyLeadingField = false;
                    if (seenEmptyField) {
                        result.append(coalesce(textBefore, textAfter));
                        result.append(fieldText);
                        seenEmptyField = false;
                    } else {
                        result.append((CharSequence) textBefore);
                        textBefore.setLength(0);
                        result.append(element.format(name2));
                    }
                }
            }
        }
        if (!seenEmptyField) {
            result.append((CharSequence) textBefore);
        }
        return result.toString();
    }

    public int numPopulatedFields(PersonName personName) {
        int i = 0;
        for (Element element : this.patternElements) {
            i += element.isPopulated(personName) ? 1 : 0;
        }
        return i;
    }

    public int numEmptyFields(PersonName name) {
        int result = 0;
        for (Element element : this.patternElements) {
            result += (element.isLiteral() || element.isPopulated(name)) ? 0 : 1;
        }
        return result;
    }

    private String coalesce(StringBuilder s1, StringBuilder s2) {
        if (endsWith(s1, s2)) {
            s2.setLength(0);
        }
        int p1 = 0;
        while (p1 < s1.length() && !Character.isWhitespace(s1.charAt(p1))) {
            p1++;
        }
        int p2 = s2.length() - 1;
        while (p2 >= 0 && !Character.isWhitespace(s2.charAt(p2))) {
            p2--;
        }
        if (p1 < s1.length()) {
            p1++;
        } else if (p2 >= 0) {
            p2--;
        }
        String result = s1.substring(0, p1) + s2.substring(p2 + 1);
        s1.setLength(0);
        s2.setLength(0);
        return result;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:?, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean endsWith(java.lang.StringBuilder r6, java.lang.StringBuilder r7) {
        /*
            r5 = this;
            int r0 = r6.length()
            r1 = 1
            int r0 = r0 - r1
            int r2 = r7.length()
            int r2 = r2 - r1
        Lb:
            if (r0 < 0) goto L1e
            if (r2 < 0) goto L1e
            char r3 = r6.charAt(r0)
            char r4 = r7.charAt(r2)
            if (r3 != r4) goto L1e
            int r0 = r0 + (-1)
            int r2 = r2 + (-1)
            goto Lb
        L1e:
            if (r2 >= 0) goto L21
            goto L22
        L21:
            r1 = 0
        L22:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.personname.PersonNamePattern.endsWith(java.lang.StringBuilder, java.lang.StringBuilder):boolean");
    }

    private PersonName hackNameForEmptyFields(PersonName originalName) {
        if (originalName.getFieldValue(PersonName.NameField.SURNAME, Collections.emptySet()) == null) {
            boolean patternHasNonInitialGivenName = false;
            Element[] elementArr = this.patternElements;
            int length = elementArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Element element = elementArr[i];
                if (element.isLiteral() || ((NameFieldImpl) element).fieldID != PersonName.NameField.GIVEN || ((NameFieldImpl) element).modifiers.containsKey(PersonName.FieldModifier.INITIAL)) {
                    i++;
                } else {
                    patternHasNonInitialGivenName = true;
                    break;
                }
            }
            if (!patternHasNonInitialGivenName) {
                return new GivenToSurnamePersonName(originalName);
            }
        }
        return originalName;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static class LiteralText implements Element {
        private String text;

        public LiteralText(String text) {
            this.text = text;
        }

        public String toString() {
            return this.text;
        }

        @Override // android.icu.impl.personname.PersonNamePattern.Element
        public boolean isLiteral() {
            return true;
        }

        @Override // android.icu.impl.personname.PersonNamePattern.Element
        public String format(PersonName name) {
            return this.text;
        }

        @Override // android.icu.impl.personname.PersonNamePattern.Element
        public boolean isPopulated(PersonName name) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class NameFieldImpl implements Element {
        private PersonName.NameField fieldID;
        private Map<PersonName.FieldModifier, FieldModifierImpl> modifiers;

        public NameFieldImpl(String fieldNameAndModifiers, PersonNameFormatterImpl formatterImpl) {
            List<PersonName.FieldModifier> modifierIDs = new ArrayList<>();
            StringTokenizer tok = new StringTokenizer(fieldNameAndModifiers, LanguageTag.SEP);
            this.fieldID = PersonName.NameField.forString(tok.nextToken());
            while (tok.hasMoreTokens()) {
                modifierIDs.add(PersonName.FieldModifier.forString(tok.nextToken()));
            }
            if (this.fieldID == PersonName.NameField.SURNAME && formatterImpl.shouldCapitalizeSurname()) {
                modifierIDs.add(PersonName.FieldModifier.ALL_CAPS);
            }
            this.modifiers = new HashMap();
            for (PersonName.FieldModifier modifierID : modifierIDs) {
                this.modifiers.put(modifierID, FieldModifierImpl.forName(modifierID, formatterImpl));
            }
            if (this.modifiers.containsKey(PersonName.FieldModifier.RETAIN) && this.modifiers.containsKey(PersonName.FieldModifier.INITIAL)) {
                FieldModifierImpl.InitialModifier initialModifier = (FieldModifierImpl.InitialModifier) this.modifiers.get(PersonName.FieldModifier.INITIAL);
                initialModifier.setRetainPunctuation(true);
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("{");
            sb.append(this.fieldID);
            for (PersonName.FieldModifier modifier : this.modifiers.keySet()) {
                sb.append(LanguageTag.SEP);
                sb.append(modifier.toString());
            }
            sb.append("}");
            return sb.toString();
        }

        @Override // android.icu.impl.personname.PersonNamePattern.Element
        public boolean isLiteral() {
            return false;
        }

        @Override // android.icu.impl.personname.PersonNamePattern.Element
        public String format(PersonName name) {
            Set<PersonName.FieldModifier> modifierIDs = new HashSet<>(this.modifiers.keySet());
            String result = name.getFieldValue(this.fieldID, modifierIDs);
            if (result != null) {
                for (PersonName.FieldModifier modifierID : modifierIDs) {
                    result = this.modifiers.get(modifierID).modifyField(result);
                }
            }
            return result;
        }

        @Override // android.icu.impl.personname.PersonNamePattern.Element
        public boolean isPopulated(PersonName name) {
            String result = format(name);
            return (result == null || result.isEmpty()) ? false : true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class GivenToSurnamePersonName implements PersonName {
        private PersonName underlyingPersonName;

        public GivenToSurnamePersonName(PersonName underlyingPersonName) {
            this.underlyingPersonName = underlyingPersonName;
        }

        public String toString() {
            return "Inverted version of " + this.underlyingPersonName.toString();
        }

        @Override // android.icu.text.PersonName
        public Locale getNameLocale() {
            return this.underlyingPersonName.getNameLocale();
        }

        @Override // android.icu.text.PersonName
        public PersonName.PreferredOrder getPreferredOrder() {
            return this.underlyingPersonName.getPreferredOrder();
        }

        @Override // android.icu.text.PersonName
        public String getFieldValue(PersonName.NameField identifier, Set<PersonName.FieldModifier> modifiers) {
            if (identifier == PersonName.NameField.SURNAME) {
                return this.underlyingPersonName.getFieldValue(PersonName.NameField.GIVEN, modifiers);
            }
            if (identifier == PersonName.NameField.GIVEN) {
                return null;
            }
            return this.underlyingPersonName.getFieldValue(identifier, modifiers);
        }
    }
}
