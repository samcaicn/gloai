package gov.nist.core;

import android.app.slice.SliceItem;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import org.apache.xpath.compiler.Keywords;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public abstract class GenericObject implements Serializable, Cloneable {
    protected static final String AND = "&";
    protected static final String AT = "@";
    protected static final String COLON = ":";
    protected static final String COMMA = ",";
    protected static final String DOT = ".";
    protected static final String DOUBLE_QUOTE = "\"";
    protected static final String EQUALS = "=";
    protected static final String GREATER_THAN = ">";
    protected static final String HT = "\t";
    protected static final String LESS_THAN = "<";
    protected static final String LPAREN = "(";
    protected static final String NEWLINE = "\r\n";
    protected static final String PERCENT = "%";
    protected static final String POUND = "#";
    protected static final String QUESTION = "?";
    protected static final String QUOTE = "'";
    protected static final String RETURN = "\n";
    protected static final String RPAREN = ")";
    protected static final String SEMICOLON = ";";
    protected static final String SLASH = "/";
    protected static final String SP = " ";
    protected static final String STAR = "*";
    protected Match matchExpression;
    protected static final Set<Class<?>> immutableClasses = new HashSet(10);
    static final String[] immutableClassNames = {"String", "Character", "Boolean", "Byte", "Short", "Integer", "Long", "Float", "Double"};
    protected int indentation = 0;
    protected String stringRepresentation = "";

    static {
        for (int i2 = 0; i2 < immutableClassNames.length; i2++) {
            try {
                immutableClasses.add(Class.forName("java.lang." + immutableClassNames[i2]));
            } catch (ClassNotFoundException e2) {
                throw new RuntimeException("Internal error", e2);
            }
        }
    }

    public static Class<?> getClassFromName(String str) {
        try {
            return Class.forName(str);
        } catch (Exception e2) {
            InternalErrorHandler.handleException(e2);
            return null;
        }
    }

    public static boolean isMySubclass(Class<?> cls) {
        return GenericObject.class.isAssignableFrom(cls);
    }

    public static Object makeClone(Object obj) {
        if (obj == null) {
            throw new NullPointerException("null obj!");
        }
        Class<?> cls = obj.getClass();
        Object obj2 = obj;
        if (immutableClasses.contains(cls)) {
            return obj;
        }
        if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            if (!componentType.isPrimitive()) {
                return ((Object[]) obj).clone();
            }
            if (componentType == Character.TYPE) {
                obj2 = ((char[]) obj).clone();
            } else if (componentType == Boolean.TYPE) {
                obj2 = ((boolean[]) obj).clone();
            }
            return componentType == Byte.TYPE ? ((byte[]) obj).clone() : componentType == Short.TYPE ? ((short[]) obj).clone() : componentType == Integer.TYPE ? ((int[]) obj).clone() : componentType == Long.TYPE ? ((long[]) obj).clone() : componentType == Float.TYPE ? ((float[]) obj).clone() : componentType == Double.TYPE ? ((double[]) obj).clone() : obj2;
        }
        if (GenericObject.class.isAssignableFrom(cls)) {
            return ((GenericObject) obj).clone();
        }
        if (GenericObjectList.class.isAssignableFrom(cls)) {
            return ((GenericObjectList) obj).clone();
        }
        if (!Cloneable.class.isAssignableFrom(cls)) {
            return obj2;
        }
        try {
            return cls.getMethod("clone", null).invoke(obj, null);
        } catch (IllegalAccessException e2) {
            return obj2;
        } catch (IllegalArgumentException e3) {
            InternalErrorHandler.handleException(e3);
            return obj2;
        } catch (NoSuchMethodException e4) {
            return obj2;
        } catch (SecurityException e5) {
            return obj2;
        } catch (InvocationTargetException e6) {
            return obj2;
        }
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e2) {
            throw new RuntimeException("Internal error");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void dbgPrint() {
        Debug.println(debugDump());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void dbgPrint(String str) {
        Debug.println(str);
    }

    public String debugDump() {
        this.stringRepresentation = "";
        Class<?> cls = getClass();
        sprint(cls.getName());
        sprint("{");
        for (Field field : cls.getDeclaredFields()) {
            if ((field.getModifiers() & 2) != 2) {
                Class<?> type = field.getType();
                String name = field.getName();
                if (name.compareTo("stringRepresentation") != 0 && name.compareTo("indentation") != 0) {
                    sprint(name + ":");
                    try {
                        if (type.isPrimitive()) {
                            String obj = type.toString();
                            sprint(obj + ":");
                            if (obj.compareTo(SliceItem.FORMAT_INT) == 0) {
                                sprint(field.getInt(this));
                            } else if (obj.compareTo("short") == 0) {
                                sprint(field.getShort(this));
                            } else if (obj.compareTo("char") == 0) {
                                sprint(field.getChar(this));
                            } else if (obj.compareTo(SliceItem.FORMAT_LONG) == 0) {
                                sprint(field.getLong(this));
                            } else if (obj.compareTo(Keywords.FUNC_BOOLEAN_STRING) == 0) {
                                sprint(field.getBoolean(this));
                            } else if (obj.compareTo("double") == 0) {
                                sprint(field.getDouble(this));
                            } else if (obj.compareTo("float") == 0) {
                                sprint(field.getFloat(this));
                            }
                        } else if (GenericObject.class.isAssignableFrom(type)) {
                            if (field.get(this) != null) {
                                sprint(((GenericObject) field.get(this)).debugDump(this.indentation + 1));
                            } else {
                                sprint("<null>");
                            }
                        } else if (!GenericObjectList.class.isAssignableFrom(type)) {
                            if (field.get(this) != null) {
                                sprint(field.get(this).getClass().getName() + ":");
                            } else {
                                sprint(type.getName() + ":");
                            }
                            sprint("{");
                            if (field.get(this) != null) {
                                sprint(field.get(this).toString());
                            } else {
                                sprint("<null>");
                            }
                            sprint("}");
                        } else if (field.get(this) != null) {
                            sprint(((GenericObjectList) field.get(this)).debugDump(this.indentation + 1));
                        } else {
                            sprint("<null>");
                        }
                    } catch (IllegalAccessException e2) {
                    } catch (Exception e3) {
                        InternalErrorHandler.handleException(e3);
                    }
                }
            }
        }
        sprint("}");
        return this.stringRepresentation;
    }

    public String debugDump(int i2) {
        this.indentation = i2;
        String debugDump = debugDump();
        this.indentation = 0;
        return debugDump;
    }

    public abstract String encode();

    public StringBuffer encode(StringBuffer stringBuffer) {
        return stringBuffer.append(encode());
    }

    public boolean equals(Object obj) {
        if (obj == null || !getClass().equals(obj.getClass())) {
            return false;
        }
        Class<?> cls = getClass();
        Class<?> cls2 = obj.getClass();
        Class<?> cls3 = cls;
        while (true) {
            Field[] declaredFields = cls3.getDeclaredFields();
            Field[] declaredFields2 = cls2.getDeclaredFields();
            for (int i2 = 0; i2 < declaredFields.length; i2++) {
                Field field = declaredFields[i2];
                Field field2 = declaredFields2[i2];
                if ((field.getModifiers() & 2) != 2) {
                    Class<?> type = field.getType();
                    String name = field.getName();
                    if (name.compareTo("stringRepresentation") != 0 && name.compareTo("indentation") != 0) {
                        try {
                            if (type.isPrimitive()) {
                                String obj2 = type.toString();
                                if (obj2.compareTo(SliceItem.FORMAT_INT) == 0) {
                                    if (field.getInt(this) != field2.getInt(obj)) {
                                        return false;
                                    }
                                } else if (obj2.compareTo("short") == 0) {
                                    if (field.getShort(this) != field2.getShort(obj)) {
                                        return false;
                                    }
                                } else if (obj2.compareTo("char") == 0) {
                                    if (field.getChar(this) != field2.getChar(obj)) {
                                        return false;
                                    }
                                } else if (obj2.compareTo(SliceItem.FORMAT_LONG) == 0) {
                                    if (field.getLong(this) != field2.getLong(obj)) {
                                        return false;
                                    }
                                } else if (obj2.compareTo(Keywords.FUNC_BOOLEAN_STRING) == 0) {
                                    if (field.getBoolean(this) != field2.getBoolean(obj)) {
                                        return false;
                                    }
                                } else if (obj2.compareTo("double") == 0) {
                                    if (field.getDouble(this) != field2.getDouble(obj)) {
                                        return false;
                                    }
                                } else if (obj2.compareTo("float") == 0 && field.getFloat(this) != field2.getFloat(obj)) {
                                    return false;
                                }
                            } else {
                                if (field2.get(obj) == field.get(this)) {
                                    return true;
                                }
                                if (field.get(this) == null || field2.get(obj) == null) {
                                    return false;
                                }
                                if ((field2.get(obj) == null && field.get(this) != null) || !field.get(this).equals(field2.get(obj))) {
                                    return false;
                                }
                            }
                        } catch (IllegalAccessException e2) {
                            InternalErrorHandler.handleException(e2);
                        }
                    }
                }
            }
            if (cls3.equals(GenericObject.class)) {
                return true;
            }
            cls3 = cls3.getSuperclass();
            cls2 = cls2.getSuperclass();
        }
    }

    protected String getIndentation() {
        char[] cArr = new char[this.indentation];
        Arrays.fill(cArr, ' ');
        return new String(cArr);
    }

    public Match getMatcher() {
        return this.matchExpression;
    }

    public boolean match(Object obj) {
        if (obj == null) {
            return true;
        }
        boolean z = false;
        if (!getClass().equals(obj.getClass())) {
            return false;
        }
        GenericObject genericObject = (GenericObject) obj;
        Field[] declaredFields = getClass().getDeclaredFields();
        Field[] declaredFields2 = obj.getClass().getDeclaredFields();
        for (int i2 = 0; i2 < declaredFields.length; i2++) {
            Field field = declaredFields[i2];
            Field field2 = declaredFields2[i2];
            if ((field.getModifiers() & 2) != 2) {
                Class<?> type = field.getType();
                String name = field.getName();
                if (name.compareTo("stringRepresentation") != 0 && name.compareTo("indentation") != 0) {
                    try {
                        if (type.isPrimitive()) {
                            String obj2 = type.toString();
                            if (obj2.compareTo(SliceItem.FORMAT_INT) == 0) {
                                if (field.getInt(this) != field2.getInt(genericObject)) {
                                    return z;
                                }
                            } else if (obj2.compareTo("short") == 0) {
                                if (field.getShort(this) != field2.getShort(genericObject)) {
                                    return z;
                                }
                            } else if (obj2.compareTo("char") == 0) {
                                if (field.getChar(this) != field2.getChar(genericObject)) {
                                    return z;
                                }
                            } else if (obj2.compareTo(SliceItem.FORMAT_LONG) == 0) {
                                if (field.getLong(this) != field2.getLong(genericObject)) {
                                    return z;
                                }
                            } else if (obj2.compareTo(Keywords.FUNC_BOOLEAN_STRING) == 0) {
                                if (field.getBoolean(this) != field2.getBoolean(genericObject)) {
                                    return z;
                                }
                            } else if (obj2.compareTo("double") == 0) {
                                if (field.getDouble(this) != field2.getDouble(genericObject)) {
                                    return z;
                                }
                            } else if (obj2.compareTo("float") == 0 && field.getFloat(this) != field2.getFloat(genericObject)) {
                                return z;
                            }
                        } else {
                            Object obj3 = field.get(this);
                            Object obj4 = field2.get(genericObject);
                            if (obj4 != null && obj3 == null) {
                                return z;
                            }
                            if ((obj4 != null || obj3 == null) && (obj4 != null || obj3 != null)) {
                                if (obj4 instanceof String) {
                                    try {
                                        if (obj3 instanceof String) {
                                            if (((String) obj4).trim().equals("")) {
                                                z = false;
                                            } else {
                                                if (((String) obj3).compareToIgnoreCase((String) obj4) != 0) {
                                                    return false;
                                                }
                                                z = false;
                                            }
                                        }
                                    } catch (IllegalAccessException e2) {
                                        e = e2;
                                        z = false;
                                        InternalErrorHandler.handleException(e);
                                    }
                                }
                                if (isMySubclass(obj3.getClass()) && !((GenericObject) obj3).match(obj4)) {
                                    return false;
                                }
                                if (!GenericObjectList.isMySubclass(obj3.getClass())) {
                                    z = false;
                                } else {
                                    if (!((GenericObjectList) obj3).match(obj4)) {
                                        return false;
                                    }
                                    z = false;
                                }
                            }
                        }
                    } catch (IllegalAccessException e3) {
                        e = e3;
                    }
                }
            }
        }
        return true;
    }

    public void merge(Object obj) {
        if (obj == null) {
            return;
        }
        if (!obj.getClass().equals(getClass())) {
            throw new IllegalArgumentException("Bad override object");
        }
        Class<?> cls = getClass();
        do {
            for (Field field : cls.getDeclaredFields()) {
                int modifiers = field.getModifiers();
                if (!Modifier.isPrivate(modifiers) && !Modifier.isStatic(modifiers) && !Modifier.isInterface(modifiers)) {
                    Class<?> type = field.getType();
                    String obj2 = type.toString();
                    try {
                        if (!type.isPrimitive()) {
                            Object obj3 = field.get(this);
                            Object obj4 = field.get(obj);
                            if (obj4 != null) {
                                if (obj3 == null) {
                                    field.set(this, obj4);
                                } else if (obj3 instanceof GenericObject) {
                                    ((GenericObject) obj3).merge(obj4);
                                } else {
                                    field.set(this, obj4);
                                }
                            }
                        } else if (obj2.compareTo(SliceItem.FORMAT_INT) == 0) {
                            field.setInt(this, field.getInt(obj));
                        } else if (obj2.compareTo("short") == 0) {
                            field.setShort(this, field.getShort(obj));
                        } else if (obj2.compareTo("char") == 0) {
                            field.setChar(this, field.getChar(obj));
                        } else if (obj2.compareTo(SliceItem.FORMAT_LONG) == 0) {
                            field.setLong(this, field.getLong(obj));
                        } else if (obj2.compareTo(Keywords.FUNC_BOOLEAN_STRING) == 0) {
                            field.setBoolean(this, field.getBoolean(obj));
                        } else if (obj2.compareTo("double") == 0) {
                            field.setDouble(this, field.getDouble(obj));
                        } else if (obj2.compareTo("float") == 0) {
                            field.setFloat(this, field.getFloat(obj));
                        }
                    } catch (IllegalAccessException e2) {
                        e2.printStackTrace();
                    }
                }
            }
            cls = cls.getSuperclass();
        } while (!cls.equals(GenericObject.class));
    }

    public void setMatcher(Match match) {
        if (match == null) {
            throw new IllegalArgumentException("null arg!");
        }
        this.matchExpression = match;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void sprint(char c2) {
        sprint(String.valueOf(c2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void sprint(double d2) {
        sprint(String.valueOf(d2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void sprint(float f2) {
        sprint(String.valueOf(f2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void sprint(int i2) {
        sprint(String.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void sprint(long j2) {
        sprint(String.valueOf(j2));
    }

    protected void sprint(Object obj) {
        sprint(obj.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void sprint(String str) {
        if (str == null) {
            this.stringRepresentation += getIndentation();
            this.stringRepresentation += "<null>\n";
            return;
        }
        if (str.compareTo("}") == 0 || str.compareTo(NavigationBarInflaterView.SIZE_MOD_END) == 0) {
            this.indentation--;
        }
        this.stringRepresentation += getIndentation();
        this.stringRepresentation += str;
        this.stringRepresentation += "\n";
        if (str.compareTo("{") == 0 || str.compareTo(NavigationBarInflaterView.SIZE_MOD_START) == 0) {
            this.indentation++;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void sprint(short s2) {
        sprint(String.valueOf((int) s2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void sprint(boolean z) {
        sprint(String.valueOf(z));
    }
}
