package android.icu.impl;

import android.icu.text.StringTransform;
import android.icu.text.SymbolTable;
import android.icu.text.UnicodeSet;
import android.icu.util.Freezable;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.text.ParsePosition;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.regex.Pattern;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class UnicodeRegex implements Cloneable, Freezable<UnicodeRegex>, StringTransform {
    private SymbolTable symbolTable;
    private static final Pattern SUPP_ESCAPE = Pattern.compile("\\\\U00([0-9a-fA-F]{6})");
    private static final UnicodeRegex STANDARD = new UnicodeRegex();
    private String bnfCommentString = "#";
    private String bnfVariableInfix = "=";
    private String bnfLineSeparator = "\n";
    private Comparator<Object> LongestFirst = new Comparator<Object>() { // from class: android.icu.impl.UnicodeRegex.1
        @Override // java.util.Comparator
        public int compare(Object obj0, Object obj1) {
            String arg0 = obj0.toString();
            String arg1 = obj1.toString();
            int len0 = arg0.length();
            int len1 = arg1.length();
            return len0 != len1 ? len1 - len0 : arg0.compareTo(arg1);
        }
    };

    public SymbolTable getSymbolTable() {
        return this.symbolTable;
    }

    public UnicodeRegex setSymbolTable(SymbolTable symbolTable) {
        this.symbolTable = symbolTable;
        return this;
    }

    /* JADX WARN: Incorrect condition in loop: B:3:0x001b */
    @Override // android.icu.text.StringTransform, android.icu.text.Transform
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String transform(java.lang.String r17) {
        /*
            r16 = this;
            r12 = r17
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r13 = r0
            android.icu.text.UnicodeSet r4 = new android.icu.text.UnicodeSet
            r4.<init>()
            java.text.ParsePosition r5 = new java.text.ParsePosition
            r0 = 0
            r5.<init>(r0)
            r0 = 0
            r1 = 0
            r14 = r0
            r15 = r1
        L17:
            int r0 = r17.length()
            if (r15 >= r0) goto L81
            char r11 = r12.charAt(r15)
            r0 = 92
            switch(r14) {
                case 0: goto L4a;
                case 1: goto L40;
                case 2: goto L39;
                case 3: goto L29;
                default: goto L26;
            }
        L26:
            r0 = r11
            goto L7b
        L29:
            r1 = 69
            if (r11 != r1) goto L31
            r14 = 0
            r0 = r11
            goto L7b
        L31:
            if (r11 == r0) goto L37
            r14 = 2
            r0 = r11
            goto L7b
        L37:
            r0 = r11
            goto L7b
        L39:
            if (r11 != r0) goto L3e
            r14 = 3
            r0 = r11
            goto L7b
        L3e:
            r0 = r11
            goto L7b
        L40:
            r0 = 81
            if (r11 != r0) goto L47
            r14 = 2
            r0 = r11
            goto L7b
        L47:
            r14 = 0
            r0 = r11
            goto L7b
        L4a:
            if (r11 != r0) goto L60
            boolean r0 = android.icu.text.UnicodeSet.resemblesPattern(r12, r15)
            if (r0 == 0) goto L5d
            r0 = r16
            r1 = r17
            r2 = r15
            r3 = r13
            int r15 = r0.processSet(r1, r2, r3, r4, r5)
            goto L7e
        L5d:
            r14 = 1
            r0 = r11
            goto L7b
        L60:
            r0 = 91
            if (r11 != r0) goto L7a
            boolean r0 = android.icu.text.UnicodeSet.resemblesPattern(r12, r15)
            if (r0 == 0) goto L78
            r6 = r16
            r7 = r17
            r8 = r15
            r9 = r13
            r10 = r4
            r0 = r11
            r11 = r5
            int r15 = r6.processSet(r7, r8, r9, r10, r11)
            goto L7e
        L78:
            r0 = r11
            goto L7b
        L7a:
            r0 = r11
        L7b:
            r13.append(r0)
        L7e:
            int r15 = r15 + 1
            goto L17
        L81:
            java.lang.String r0 = r13.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.UnicodeRegex.transform(java.lang.String):java.lang.String");
    }

    public static String fix(String regex) {
        return STANDARD.transform(regex);
    }

    public static Pattern compile(String regex) {
        return Pattern.compile(STANDARD.transform(regex));
    }

    public static Pattern compile(String regex, int options) {
        return Pattern.compile(STANDARD.transform(regex), options);
    }

    public String compileBnf(String bnfLines) {
        return compileBnf(Arrays.asList(bnfLines.split("\\r\\n?|\\n")));
    }

    public String compileBnf(List<String> lines) {
        Map<String, String> variables = getVariables(lines);
        Set<String> unused = new LinkedHashSet<>(variables.keySet());
        for (int i = 0; i < 2; i++) {
            for (Map.Entry<String, String> entry : variables.entrySet()) {
                String variable = entry.getKey();
                String definition = entry.getValue();
                for (Map.Entry<String, String> entry2 : variables.entrySet()) {
                    String variable2 = entry2.getKey();
                    String definition2 = entry2.getValue();
                    if (!variable.equals(variable2)) {
                        String altered2 = definition2.replace(variable, definition);
                        if (!altered2.equals(definition2)) {
                            unused.remove(variable);
                            variables.put(variable2, altered2);
                        }
                    }
                }
            }
        }
        int i2 = unused.size();
        if (i2 != 1) {
            throw new IllegalArgumentException("Not a single root: " + unused);
        }
        return variables.get(unused.iterator().next());
    }

    public String getBnfCommentString() {
        return this.bnfCommentString;
    }

    public void setBnfCommentString(String bnfCommentString) {
        this.bnfCommentString = bnfCommentString;
    }

    public String getBnfVariableInfix() {
        return this.bnfVariableInfix;
    }

    public void setBnfVariableInfix(String bnfVariableInfix) {
        this.bnfVariableInfix = bnfVariableInfix;
    }

    public String getBnfLineSeparator() {
        return this.bnfLineSeparator;
    }

    public void setBnfLineSeparator(String bnfLineSeparator) {
        this.bnfLineSeparator = bnfLineSeparator;
    }

    public static List<String> appendLines(List<String> result, String file, String encoding) throws IOException {
        InputStream is = new FileInputStream(file);
        try {
            return appendLines(result, is, encoding);
        } finally {
            is.close();
        }
    }

    public static List<String> appendLines(List<String> result, InputStream inputStream, String encoding) throws UnsupportedEncodingException, IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(inputStream, encoding == null ? "UTF-8" : encoding));
        while (true) {
            String line = in.readLine();
            if (line != null) {
                result.add(line);
            } else {
                return result;
            }
        }
    }

    @Override // android.icu.util.Freezable
    public UnicodeRegex cloneAsThawed() {
        try {
            return (UnicodeRegex) clone();
        } catch (CloneNotSupportedException e) {
            throw new IllegalArgumentException();
        }
    }

    @Override // android.icu.util.Freezable
    public UnicodeRegex freeze() {
        return this;
    }

    @Override // android.icu.util.Freezable
    public boolean isFrozen() {
        return true;
    }

    private int processSet(String regex, int i, StringBuilder result, UnicodeSet temp, ParsePosition pos) {
        try {
            pos.setIndex(i);
            UnicodeSet x = temp.clear().applyPattern(regex, pos, this.symbolTable, 0);
            x.complement().complement();
            String pattern = x.toPattern(false);
            if (pattern.contains("\\U")) {
                pattern = SUPP_ESCAPE.matcher(pattern).replaceAll("\\\\x{$1}");
            }
            result.append(pattern);
            int i2 = pos.getIndex() - 1;
            return i2;
        } catch (Exception e) {
            throw ((IllegalArgumentException) new IllegalArgumentException("Error in " + regex).initCause(e));
        }
    }

    private Map<String, String> getVariables(List<String> lines) {
        int hashPos;
        Map<String, String> variables = new TreeMap<>((Comparator<? super String>) this.LongestFirst);
        String variable = null;
        StringBuffer definition = new StringBuffer();
        int count = 0;
        Iterator<String> it = lines.iterator();
        while (it.hasNext()) {
            String line = it.next();
            count++;
            if (line.length() != 0) {
                if (line.charAt(0) == 65279) {
                    line = line.substring(1);
                }
                if (this.bnfCommentString != null && (hashPos = line.indexOf(this.bnfCommentString)) >= 0) {
                    line = line.substring(0, hashPos);
                }
                String trimline = line.trim();
                if (trimline.length() == 0) {
                    continue;
                } else {
                    String linePart = line;
                    if (linePart.trim().length() != 0) {
                        boolean terminated = trimline.endsWith(";");
                        if (terminated) {
                            linePart = linePart.substring(0, linePart.lastIndexOf(59));
                        }
                        int equalsPos = linePart.indexOf(this.bnfVariableInfix);
                        if (equalsPos >= 0) {
                            if (variable != null) {
                                throw new IllegalArgumentException("Missing ';' before " + count + ") " + line);
                            }
                            variable = linePart.substring(0, equalsPos).trim();
                            if (variables.containsKey(variable)) {
                                throw new IllegalArgumentException("Duplicate variable definition in " + line);
                            }
                            definition.append(linePart.substring(equalsPos + 1).trim());
                        } else {
                            if (variable == null) {
                                throw new IllegalArgumentException("Missing '=' at " + count + ") " + line);
                            }
                            definition.append(this.bnfLineSeparator).append(linePart);
                        }
                        if (terminated) {
                            variables.put(variable, definition.toString());
                            variable = null;
                            definition.setLength(0);
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        if (variable != null) {
            throw new IllegalArgumentException("Missing ';' at end");
        }
        return variables;
    }
}
