package gov.nist.javax.sip.header;

import android.app.slice.SliceItem;
import gov.nist.core.GenericObject;
import gov.nist.core.GenericObjectList;
import gov.nist.core.InternalErrorHandler;
import java.lang.reflect.Field;
import org.apache.xpath.compiler.Keywords;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public abstract class SIPObject extends GenericObject {
    @Override // gov.nist.core.GenericObject
    public void dbgPrint() {
        super.dbgPrint();
    }

    @Override // gov.nist.core.GenericObject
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
                    }
                }
            }
        }
        sprint("}");
        return this.stringRepresentation;
    }

    @Override // gov.nist.core.GenericObject
    public String debugDump(int i2) {
        int i3 = this.indentation;
        this.indentation = i2;
        String debugDump = debugDump();
        this.indentation = i3;
        return debugDump;
    }

    @Override // gov.nist.core.GenericObject
    public abstract String encode();

    @Override // gov.nist.core.GenericObject
    public StringBuffer encode(StringBuffer stringBuffer) {
        return stringBuffer.append(encode());
    }

    @Override // gov.nist.core.GenericObject
    public boolean equals(Object obj) {
        boolean z = false;
        if (!getClass().equals(obj.getClass())) {
            return false;
        }
        SIPObject sIPObject = (SIPObject) obj;
        Class<?> cls = getClass();
        Class<?> cls2 = obj.getClass();
        Class<?> cls3 = cls;
        while (true) {
            Field[] declaredFields = cls3.getDeclaredFields();
            if (!cls2.equals(cls3)) {
                return z;
            }
            Field[] declaredFields2 = cls2.getDeclaredFields();
            int i2 = 0;
            while (i2 < declaredFields.length) {
                Field field = declaredFields[i2];
                Field field2 = declaredFields2[i2];
                int modifiers = field.getModifiers();
                if ((modifiers & 2) != 2) {
                    Class<?> type = field.getType();
                    String name = field.getName();
                    if (name.compareTo("stringRepresentation") != 0 && name.compareTo("indentation") != 0) {
                        try {
                            if (type.isPrimitive()) {
                                String obj2 = type.toString();
                                if (obj2.compareTo(SliceItem.FORMAT_INT) == 0) {
                                    if (field.getInt(this) != field2.getInt(sIPObject)) {
                                        return z;
                                    }
                                } else if (obj2.compareTo("short") == 0) {
                                    if (field.getShort(this) != field2.getShort(sIPObject)) {
                                        return z;
                                    }
                                } else if (obj2.compareTo("char") == 0) {
                                    if (field.getChar(this) != field2.getChar(sIPObject)) {
                                        return z;
                                    }
                                } else if (obj2.compareTo(SliceItem.FORMAT_LONG) == 0) {
                                    if (field.getLong(this) != field2.getLong(sIPObject)) {
                                        return z;
                                    }
                                } else if (obj2.compareTo(Keywords.FUNC_BOOLEAN_STRING) == 0) {
                                    if (field.getBoolean(this) != field2.getBoolean(sIPObject)) {
                                        return z;
                                    }
                                } else if (obj2.compareTo("double") == 0) {
                                    if (field.getDouble(this) != field2.getDouble(sIPObject)) {
                                        return z;
                                    }
                                } else if (obj2.compareTo("float") == 0 && field.getFloat(this) != field2.getFloat(sIPObject)) {
                                    return z;
                                }
                            } else if (field2.get(sIPObject) != field.get(this)) {
                                if (field.get(this) == null && field2.get(sIPObject) != null) {
                                    return z;
                                }
                                if ((field2.get(sIPObject) == null && field.get(this) != null) || !field.get(this).equals(field2.get(sIPObject))) {
                                    return z;
                                }
                            }
                        } catch (IllegalAccessException e2) {
                            System.out.println("accessed field " + name);
                            System.out.println("modifier  " + modifiers);
                            System.out.println("modifier.private  2");
                            InternalErrorHandler.handleException(e2);
                        }
                    }
                }
                i2++;
                z = false;
            }
            if (cls3.equals(SIPObject.class)) {
                return true;
            }
            cls3 = cls3.getSuperclass();
            cls2 = cls2.getSuperclass();
            z = false;
        }
    }

    @Override // gov.nist.core.GenericObject
    public boolean match(Object obj) {
        if (obj == null) {
            return true;
        }
        boolean z = false;
        if (!getClass().equals(obj.getClass())) {
            return false;
        }
        GenericObject genericObject = (GenericObject) obj;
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
                                } else if (obj2.compareTo("float") != 0) {
                                    InternalErrorHandler.handleException("unknown type");
                                } else if (field.getFloat(this) != field2.getFloat(genericObject)) {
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
                                    if (obj4 != null && GenericObject.isMySubclass(obj3.getClass()) && GenericObject.isMySubclass(obj4.getClass()) && obj3.getClass().equals(obj4.getClass()) && ((GenericObject) obj4).getMatcher() != null) {
                                        if (!((GenericObject) obj4).getMatcher().match(((GenericObject) obj3).encode())) {
                                            return false;
                                        }
                                        z = false;
                                    } else {
                                        if (GenericObject.isMySubclass(obj3.getClass()) && !((GenericObject) obj3).match(obj4)) {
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
                            }
                        } catch (IllegalAccessException e3) {
                            e = e3;
                        }
                    }
                }
            }
            if (cls3.equals(SIPObject.class)) {
                return true;
            }
            cls3 = cls3.getSuperclass();
            cls2 = cls2.getSuperclass();
        }
    }

    public String toString() {
        return encode();
    }
}
