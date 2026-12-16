package libcore.internal;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public class Java11LanguageFeatures {
    public static String collectUpperCaseStrings(List<String> list) {
        return (String) list.stream().map(new Function() { // from class: libcore.internal.Java11LanguageFeatures$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                String upperCase;
                upperCase = ((String) obj).toUpperCase();
                return upperCase;
            }
        }).collect(Collectors.joining(" "));
    }

    public static String guessTheString(String guess) {
        if (!("The answer to the universe, life and everything" instanceof String)) {
            return null;
        }
        if (guess.equals("The answer to the universe, life and everything")) {
            return "The answer to the universe, life and everything";
        }
        return "";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public static class Person {
        private final String name;
        private final Vocabulary vocabulary = new Vocabulary();

        public Person(String name) {
            this.name = name;
        }

        public String greet() throws NoSuchMethodException, InvocationTargetException, NoSuchFieldException, IllegalAccessException {
            Method greetFn = Vocabulary.class.getDeclaredMethod("greet", new Class[0]);
            return (String) greetFn.invoke(this.vocabulary, new Object[0]);
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
        private class Vocabulary {
            private Vocabulary() {
            }

            private String greet() throws NoSuchFieldException, IllegalAccessException {
                Field nameField = Person.class.getDeclaredField("name");
                String nameValue = (String) nameField.get(Person.this);
                return "Hello " + nameValue;
            }
        }
    }
}
