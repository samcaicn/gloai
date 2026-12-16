package android.icu.impl.personname;

import android.icu.lang.UCharacter;
import android.icu.text.BreakIterator;
import android.icu.text.CaseMap;
import android.icu.text.PersonName;
import android.icu.text.SimpleFormatter;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public abstract class FieldModifierImpl {
    private static final FieldModifierImpl NOOP_MODIFIER = new FieldModifierImpl() { // from class: android.icu.impl.personname.FieldModifierImpl.1
        @Override // android.icu.impl.personname.FieldModifierImpl
        public String modifyField(String fieldValue) {
            return fieldValue;
        }
    };
    private static final FieldModifierImpl NULL_MODIFIER = new FieldModifierImpl() { // from class: android.icu.impl.personname.FieldModifierImpl.2
        @Override // android.icu.impl.personname.FieldModifierImpl
        public String modifyField(String fieldValue) {
            return "";
        }
    };
    private static final FieldModifierImpl MONOGRAM_MODIFIER = new FieldModifierImpl() { // from class: android.icu.impl.personname.FieldModifierImpl.3
        @Override // android.icu.impl.personname.FieldModifierImpl
        public String modifyField(String fieldValue) {
            return FieldModifierImpl.getFirstGrapheme(fieldValue);
        }
    };

    public abstract String modifyField(String str);

    FieldModifierImpl() {
    }

    public static FieldModifierImpl forName(PersonName.FieldModifier modifierID, PersonNameFormatterImpl formatterImpl) {
        switch (modifierID) {
            case INFORMAL:
                return NOOP_MODIFIER;
            case PREFIX:
                return NULL_MODIFIER;
            case CORE:
                return NOOP_MODIFIER;
            case ALL_CAPS:
                return new AllCapsModifier(formatterImpl.getLocale());
            case INITIAL_CAP:
                return new InitialCapModifier(formatterImpl.getLocale());
            case INITIAL:
                return new InitialModifier(formatterImpl.getLocale(), formatterImpl.getInitialPattern(), formatterImpl.getInitialSequencePattern());
            case RETAIN:
                return NOOP_MODIFIER;
            case MONOGRAM:
                return MONOGRAM_MODIFIER;
            case GENITIVE:
                return NOOP_MODIFIER;
            case VOCATIVE:
                return NOOP_MODIFIER;
            default:
                throw new IllegalArgumentException("Invalid modifier ID " + modifierID);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class AllCapsModifier extends FieldModifierImpl {
        private final Locale locale;

        public AllCapsModifier(Locale locale) {
            this.locale = locale;
        }

        @Override // android.icu.impl.personname.FieldModifierImpl
        public String modifyField(String fieldValue) {
            return UCharacter.toUpperCase(this.locale, fieldValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class InitialCapModifier extends FieldModifierImpl {
        private static final CaseMap.Title TO_TITLE_WHOLE_STRING_NO_LOWERCASE = CaseMap.toTitle().wholeString().noLowercase();
        private final Locale locale;

        public InitialCapModifier(Locale locale) {
            this.locale = locale;
        }

        @Override // android.icu.impl.personname.FieldModifierImpl
        public String modifyField(String fieldValue) {
            return TO_TITLE_WHOLE_STRING_NO_LOWERCASE.apply(this.locale, null, fieldValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class InitialModifier extends FieldModifierImpl {
        private final SimpleFormatter initialFormatter;
        private final SimpleFormatter initialSequenceFormatter;
        private final Locale locale;
        private boolean retainPunctuation = false;

        public InitialModifier(Locale locale, String initialPattern, String initialSequencePattern) {
            this.locale = locale;
            this.initialFormatter = SimpleFormatter.compile(initialPattern);
            this.initialSequenceFormatter = SimpleFormatter.compile(initialSequencePattern);
        }

        public void setRetainPunctuation(boolean retain) {
            this.retainPunctuation = retain;
        }

        @Override // android.icu.impl.personname.FieldModifierImpl
        public String modifyField(String fieldValue) {
            String separator = "";
            String result = null;
            BreakIterator bi = BreakIterator.getWordInstance(this.locale);
            bi.setText(fieldValue);
            int wordStart = bi.first();
            for (int wordEnd = bi.next(); wordEnd != -1; wordEnd = bi.next()) {
                String word = fieldValue.substring(wordStart, wordEnd);
                if (!Character.isLetter(word.charAt(0))) {
                    if (Character.isWhitespace(word.charAt(0))) {
                        separator = separator + word.charAt(0);
                    } else {
                        separator = separator + word;
                    }
                } else {
                    String curInitial = FieldModifierImpl.getFirstGrapheme(word);
                    if (result == null) {
                        result = this.initialFormatter.format(curInitial);
                    } else if (this.retainPunctuation) {
                        result = result + separator + this.initialFormatter.format(curInitial);
                        separator = "";
                    } else {
                        result = this.initialSequenceFormatter.format(result, this.initialFormatter.format(curInitial));
                    }
                }
                wordStart = wordEnd;
            }
            return result;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getFirstGrapheme(String s) {
        if (s.isEmpty()) {
            return "";
        }
        BreakIterator bi = BreakIterator.getCharacterInstance(Locale.ROOT);
        bi.setText(s);
        return s.substring(0, bi.next());
    }
}
