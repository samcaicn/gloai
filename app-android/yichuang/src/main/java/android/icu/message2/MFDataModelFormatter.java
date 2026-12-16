package android.icu.message2;

import android.icu.message2.MFDataModel;
import android.icu.message2.MFDataModelFormatter;
import android.icu.util.Calendar;
import android.icu.util.CurrencyAmount;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
class MFDataModelFormatter {
    private static final MFFunctionRegistry EMPTY_REGISTY = MFFunctionRegistry.builder().build();
    private final MFFunctionRegistry customFunctions;
    private final MFDataModel.Message dm;
    private final Locale locale;
    private final MFFunctionRegistry standardFunctions;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MFDataModelFormatter(MFDataModel.Message dm, Locale locale, MFFunctionRegistry customFunctionRegistry) {
        this.locale = locale;
        this.dm = dm;
        this.customFunctions = customFunctionRegistry == null ? EMPTY_REGISTY : customFunctionRegistry;
        this.standardFunctions = MFFunctionRegistry.builder().setFormatter("datetime", new DateTimeFormatterFactory("datetime")).setFormatter("date", new DateTimeFormatterFactory("date")).setFormatter("time", new DateTimeFormatterFactory("time")).setDefaultFormatterNameForType(Date.class, "datetime").setDefaultFormatterNameForType(Calendar.class, "datetime").setDefaultFormatterNameForType(java.util.Calendar.class, "datetime").setFormatter("number", new NumberFormatterFactory("number")).setFormatter("integer", new NumberFormatterFactory("integer")).setDefaultFormatterNameForType(Integer.class, "number").setDefaultFormatterNameForType(Double.class, "number").setDefaultFormatterNameForType(Number.class, "number").setDefaultFormatterNameForType(CurrencyAmount.class, "number").setFormatter("string", new IdentityFormatterFactory()).setDefaultFormatterNameForType(String.class, "string").setDefaultFormatterNameForType(CharSequence.class, "string").setSelector("number", new NumberFormatterFactory("number")).setSelector("integer", new NumberFormatterFactory("integer")).setSelector("string", new TextSelectorFactory()).setSelector("icu:gender", new TextSelectorFactory()).build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String format(Map<String, Object> arguments) {
        Map<String, Object> variables;
        MFDataModel.Pattern patternToRender;
        if (arguments == null) {
            arguments = new HashMap();
        }
        if (this.dm instanceof MFDataModel.PatternMessage) {
            MFDataModel.PatternMessage pm = (MFDataModel.PatternMessage) this.dm;
            variables = resolveDeclarations(pm.declarations, arguments);
            patternToRender = pm.pattern;
        } else if (this.dm instanceof MFDataModel.SelectMessage) {
            MFDataModel.SelectMessage sm = (MFDataModel.SelectMessage) this.dm;
            variables = resolveDeclarations(sm.declarations, arguments);
            patternToRender = findBestMatchingPattern(sm, variables, arguments);
        } else {
            formattingError("");
            return "ERROR!";
        }
        if (patternToRender == null) {
            return "ERROR!";
        }
        StringBuilder result = new StringBuilder();
        for (MFDataModel.PatternPart part : patternToRender.parts) {
            if (part instanceof MFDataModel.StringPart) {
                MFDataModel.StringPart strPart = (MFDataModel.StringPart) part;
                result.append(strPart.value);
            } else if (part instanceof MFDataModel.Expression) {
                FormattedPlaceholder formattedExpression = formatExpression((MFDataModel.Expression) part, variables, arguments);
                result.append(formattedExpression.getFormattedValue().toString());
            } else if (!(part instanceof MFDataModel.Markup) && !(part instanceof MFDataModel.UnsupportedExpression)) {
                formattingError("Unknown part type: " + part);
            }
        }
        return result.toString();
    }

    private MFDataModel.Pattern findBestMatchingPattern(MFDataModel.SelectMessage sm, Map<String, Object> variables, Map<String, Object> arguments) {
        List<MFDataModel.Expression> selectors = sm.selectors;
        List<ResolvedSelector> res = new ArrayList<>(selectors.size());
        for (MFDataModel.Expression sel : selectors) {
            FormattedPlaceholder fph = formatExpression(sel, variables, arguments);
            String functionName = null;
            Object argument = null;
            Map<String, Object> options = new HashMap<>();
            if (fph.getInput() instanceof ResolvedExpression) {
                ResolvedExpression re = (ResolvedExpression) fph.getInput();
                argument = re.argument;
                functionName = re.functionName;
                options.putAll(re.options);
            } else if (fph.getInput() instanceof MFDataModel.VariableExpression) {
                MFDataModel.VariableExpression ve = (MFDataModel.VariableExpression) fph.getInput();
                argument = resolveLiteralOrVariable(ve.arg, variables, arguments);
                if (ve.annotation instanceof MFDataModel.FunctionAnnotation) {
                    functionName = ((MFDataModel.FunctionAnnotation) ve.annotation).name;
                }
            } else if (fph.getInput() instanceof MFDataModel.LiteralExpression) {
                MFDataModel.LiteralExpression le = (MFDataModel.LiteralExpression) fph.getInput();
                argument = le.arg;
                if (le.annotation instanceof MFDataModel.FunctionAnnotation) {
                    functionName = ((MFDataModel.FunctionAnnotation) le.annotation).name;
                }
            }
            SelectorFactory funcFactory = this.standardFunctions.getSelector(functionName);
            if (funcFactory == null) {
                funcFactory = this.customFunctions.getSelector(functionName);
            }
            if (funcFactory != null) {
                Selector selectorFunction = funcFactory.createSelector(this.locale, options);
                ResolvedSelector rs = new ResolvedSelector(argument, options, selectorFunction);
                res.add(rs);
            } else {
                throw new IllegalArgumentException("Unknown selector type: " + functionName);
            }
        }
        if (res.size() != selectors.size()) {
            throw new IllegalArgumentException("Something went wrong, not enough selector functions, " + res.size() + " vs. " + selectors.size());
        }
        List<List<String>> pref = new ArrayList<>();
        for (int i = 0; i < res.size(); i++) {
            List<String> keys = new ArrayList<>();
            for (MFDataModel.Variant var : sm.variants) {
                MFDataModel.LiteralOrCatchallKey key = var.keys.get(i);
                if (key instanceof MFDataModel.CatchallKey) {
                    keys.add("*");
                } else if (key instanceof MFDataModel.Literal) {
                    String ks = ((MFDataModel.Literal) key).value;
                    keys.add(ks);
                } else {
                    formattingError("Literal expected, but got " + key);
                }
            }
            ResolvedSelector rv = res.get(i);
            pref.add(matchSelectorKeys(rv, keys));
        }
        List<MFDataModel.Variant> vars = new ArrayList<>();
        for (MFDataModel.Variant var2 : sm.variants) {
            int found = 0;
            for (int i2 = 0; i2 < pref.size(); i2++) {
                MFDataModel.LiteralOrCatchallKey key2 = var2.keys.get(i2);
                if (!(key2 instanceof MFDataModel.CatchallKey)) {
                    if (!(key2 instanceof MFDataModel.Literal)) {
                        formattingError("Literal expected");
                    }
                    String ks2 = ((MFDataModel.Literal) key2).value;
                    if (!pref.get(i2).contains(ks2)) {
                        break;
                    }
                }
                found++;
            }
            if (found == pref.size()) {
                vars.add(var2);
            }
        }
        List<IntVarTuple> sortable = new ArrayList<>();
        for (MFDataModel.Variant var3 : vars) {
            sortable.add(new IntVarTuple(-1, var3));
        }
        int len = pref.size();
        for (int i3 = len - 1; i3 >= 0; i3--) {
            List<String> matches = pref.get(i3);
            int minpref = matches.size();
            for (IntVarTuple tuple : sortable) {
                int matchpref = minpref;
                MFDataModel.LiteralOrCatchallKey key3 = tuple.variant.keys.get(i3);
                if (!(key3 instanceof MFDataModel.CatchallKey)) {
                    if (!(key3 instanceof MFDataModel.Literal)) {
                        formattingError("Literal expected");
                    }
                    String ks3 = ((MFDataModel.Literal) key3).value;
                    matchpref = matches.indexOf(ks3);
                }
                tuple.integer = matchpref;
            }
            sortable.sort(new Comparator() { // from class: android.icu.message2.MFDataModelFormatter$$ExternalSyntheticLambda0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    int sortVariants;
                    sortVariants = MFDataModelFormatter.sortVariants((MFDataModelFormatter.IntVarTuple) obj, (MFDataModelFormatter.IntVarTuple) obj2);
                    return sortVariants;
                }
            });
        }
        IntVarTuple var4 = sortable.get(0);
        MFDataModel.Pattern patternToRender = var4.variant.value;
        if (patternToRender == null) {
            throw new IllegalArgumentException("The selection went wrong, cannot select any option.");
        }
        return patternToRender;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int sortVariants(IntVarTuple o1, IntVarTuple o2) {
        int result = Integer.compare(o1.integer, o2.integer);
        if (result != 0) {
            return result;
        }
        List<MFDataModel.LiteralOrCatchallKey> v1 = o1.variant.keys;
        List<MFDataModel.LiteralOrCatchallKey> v2 = o1.variant.keys;
        if (v1.size() != v2.size()) {
            formattingError("The number of keys is not equal.");
        }
        for (int i = 0; i < v1.size(); i++) {
            MFDataModel.LiteralOrCatchallKey k1 = v1.get(i);
            MFDataModel.LiteralOrCatchallKey k2 = v2.get(i);
            String s1 = k1 instanceof MFDataModel.Literal ? ((MFDataModel.Literal) k1).value : "*";
            String s2 = k2 instanceof MFDataModel.Literal ? ((MFDataModel.Literal) k2).value : "*";
            int cmp = s1.compareTo(s2);
            if (cmp != 0) {
                return cmp;
            }
        }
        return 0;
    }

    private List<String> matchSelectorKeys(ResolvedSelector rv, List<String> keys) {
        return rv.selectorFunction.matches(rv.argument, keys, rv.options);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class ResolvedSelector {
        final Object argument;
        final Map<String, Object> options;
        final Selector selectorFunction;

        public ResolvedSelector(Object argument, Map<String, Object> options, Selector selectorFunction) {
            this.argument = argument;
            this.options = new HashMap(options);
            this.selectorFunction = selectorFunction;
        }
    }

    private static void formattingError(String message) {
        throw new IllegalArgumentException(message);
    }

    private FormatterFactory getFormattingFunctionFactoryByName(Object toFormat, String functionName) {
        if (functionName == null || functionName.isEmpty()) {
            if (toFormat == null) {
                return null;
            }
            Class<?> clazz = toFormat.getClass();
            functionName = this.standardFunctions.getDefaultFormatterNameForType(clazz);
            if (functionName == null) {
                functionName = this.customFunctions.getDefaultFormatterNameForType(clazz);
            }
            if (functionName == null) {
                throw new IllegalArgumentException("Object to format without a function, and unknown type: " + toFormat.getClass().getName());
            }
        }
        FormatterFactory func = this.standardFunctions.getFormatter(functionName);
        if (func == null) {
            return this.customFunctions.getFormatter(functionName);
        }
        return func;
    }

    private static Object resolveLiteralOrVariable(MFDataModel.LiteralOrVariableRef value, Map<String, Object> localVars, Map<String, Object> arguments) {
        if (value instanceof MFDataModel.Literal) {
            String val = ((MFDataModel.Literal) value).value;
            Number nr = OptUtils.asNumber(val);
            if (nr != null) {
                return nr;
            }
            return val;
        }
        if (value instanceof MFDataModel.VariableRef) {
            String varName = ((MFDataModel.VariableRef) value).name;
            Object val2 = localVars.get(varName);
            if (val2 == null) {
                val2 = localVars.get(varName);
            }
            if (val2 == null) {
                return arguments.get(varName);
            }
            return val2;
        }
        return value;
    }

    private static Map<String, Object> convertOptions(Map<String, MFDataModel.Option> options, Map<String, Object> localVars, Map<String, Object> arguments) {
        Map<String, Object> result = new HashMap<>();
        for (MFDataModel.Option option : options.values()) {
            result.put(option.name, resolveLiteralOrVariable(option.value, localVars, arguments));
        }
        return result;
    }

    private FormattedPlaceholder formatExpression(MFDataModel.Expression expression, Map<String, Object> variables, Map<String, Object> arguments) {
        MFDataModel.Annotation annotation;
        String fallbackString;
        String functionName = null;
        Object toFormat = null;
        Map<String, Object> options = new HashMap<>();
        if (expression instanceof MFDataModel.VariableExpression) {
            MFDataModel.VariableExpression varPart = (MFDataModel.VariableExpression) expression;
            fallbackString = "{$" + varPart.arg.name + "}";
            annotation = varPart.annotation;
            Object resolved = resolveLiteralOrVariable(varPart.arg, variables, arguments);
            if (resolved instanceof FormattedPlaceholder) {
                Object input = ((FormattedPlaceholder) resolved).getInput();
                if (input instanceof ResolvedExpression) {
                    ResolvedExpression re = (ResolvedExpression) input;
                    toFormat = re.argument;
                    functionName = re.functionName;
                    options.putAll(re.options);
                } else {
                    toFormat = input;
                }
            } else {
                toFormat = resolved;
            }
        } else if (expression instanceof MFDataModel.FunctionExpression) {
            MFDataModel.FunctionExpression fe = (MFDataModel.FunctionExpression) expression;
            fallbackString = "{:" + fe.annotation.name + "}";
            annotation = fe.annotation;
        } else if (expression instanceof MFDataModel.LiteralExpression) {
            MFDataModel.LiteralExpression le = (MFDataModel.LiteralExpression) expression;
            annotation = le.annotation;
            fallbackString = "{|" + le.arg.value + "|}";
            toFormat = resolveLiteralOrVariable(le.arg, variables, arguments);
        } else {
            if (expression instanceof MFDataModel.Markup) {
                return new FormattedPlaceholder(expression, new PlainStringFormattedValue(""));
            }
            MFDataModel.UnsupportedExpression ue = (MFDataModel.UnsupportedExpression) expression;
            char sigil = ue.annotation.source.charAt(0);
            return new FormattedPlaceholder(expression, new PlainStringFormattedValue("{" + sigil + "}"));
        }
        if (annotation instanceof MFDataModel.FunctionAnnotation) {
            MFDataModel.FunctionAnnotation fa = (MFDataModel.FunctionAnnotation) annotation;
            if (functionName != null && !functionName.equals(fa.name)) {
                formattingError("invalid function overrides, '" + functionName + "' <> '" + fa.name + "'");
            }
            functionName = fa.name;
            Map<String, Object> newOptions = convertOptions(fa.options, variables, arguments);
            options.putAll(newOptions);
        } else if (annotation instanceof MFDataModel.UnsupportedAnnotation) {
            return new FormattedPlaceholder(expression, new PlainStringFormattedValue(fallbackString));
        }
        FormatterFactory funcFactory = getFormattingFunctionFactoryByName(toFormat, functionName);
        if (funcFactory == null) {
            return new FormattedPlaceholder(expression, new PlainStringFormattedValue(fallbackString));
        }
        Formatter ff = funcFactory.createFormatter(this.locale, options);
        String res = ff.formatToString(toFormat, arguments);
        if (res == null) {
            res = fallbackString;
        }
        ResolvedExpression resExpression = new ResolvedExpression(toFormat, functionName, options);
        return new FormattedPlaceholder(resExpression, new PlainStringFormattedValue(res));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class ResolvedExpression implements MFDataModel.Expression {
        final Object argument;
        final String functionName;
        final Map<String, Object> options;

        public ResolvedExpression(Object argument, String functionName, Map<String, Object> options) {
            this.argument = argument;
            this.functionName = functionName;
            this.options = options;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:6|(2:20|21)(2:8|(2:10|11)(2:19|16))|12|13|15|16|4) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.Map<java.lang.String, java.lang.Object> resolveDeclarations(java.util.List<android.icu.message2.MFDataModel.Declaration> r7, java.util.Map<java.lang.String, java.lang.Object> r8) {
        /*
            r6 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            if (r7 == 0) goto L3f
            java.util.Iterator r1 = r7.iterator()
        Lb:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3f
            java.lang.Object r2 = r1.next()
            android.icu.message2.MFDataModel$Declaration r2 = (android.icu.message2.MFDataModel.Declaration) r2
            boolean r3 = r2 instanceof android.icu.message2.MFDataModel.InputDeclaration
            if (r3 == 0) goto L26
            r3 = r2
            android.icu.message2.MFDataModel$InputDeclaration r3 = (android.icu.message2.MFDataModel.InputDeclaration) r3
            java.lang.String r3 = r3.name
            r4 = r2
            android.icu.message2.MFDataModel$InputDeclaration r4 = (android.icu.message2.MFDataModel.InputDeclaration) r4
            android.icu.message2.MFDataModel$VariableExpression r4 = r4.value
            goto L34
        L26:
            boolean r3 = r2 instanceof android.icu.message2.MFDataModel.LocalDeclaration
            if (r3 == 0) goto Lb
            r3 = r2
            android.icu.message2.MFDataModel$LocalDeclaration r3 = (android.icu.message2.MFDataModel.LocalDeclaration) r3
            java.lang.String r3 = r3.name
            r4 = r2
            android.icu.message2.MFDataModel$LocalDeclaration r4 = (android.icu.message2.MFDataModel.LocalDeclaration) r4
            android.icu.message2.MFDataModel$Expression r4 = r4.value
        L34:
            android.icu.message2.FormattedPlaceholder r5 = r6.formatExpression(r4, r0, r8)     // Catch: java.lang.Exception -> L3d
            r0.put(r3, r5)     // Catch: java.lang.Exception -> L3d
            goto L3e
        L3d:
            r5 = move-exception
        L3e:
            goto Lb
        L3f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.message2.MFDataModelFormatter.resolveDeclarations(java.util.List, java.util.Map):java.util.Map");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class IntVarTuple {
        int integer;
        final MFDataModel.Variant variant;

        public IntVarTuple(int integer, MFDataModel.Variant variant) {
            this.integer = integer;
            this.variant = variant;
        }
    }
}
