package gov.nist.javax.sip.address;

import android.app.slice.SliceItem;
import gov.nist.core.GenericObject;
import gov.nist.core.GenericObjectList;
import gov.nist.core.InternalErrorHandler;
import java.lang.reflect.Field;
import org.apache.xpath.compiler.Keywords;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public abstract class NetObject extends GenericObject {
    protected static final String CORE_PACKAGE = "gov.nist.core";
    protected static final String GRUU = "gr";
    protected static final String LR = "lr";
    protected static final String MADDR = "maddr";
    protected static final String METHOD = "method";
    protected static final String NET_PACKAGE = "gov.nist.javax.sip.address";
    protected static final String PARSER_PACKAGE = "gov.nist.javax.sip.parser";
    protected static final String PHONE = "phone";
    protected static final String SIP = "sip";
    protected static final String SIPS = "sips";
    protected static final String TCP = "tcp";
    protected static final String TLS = "tls";
    protected static final String TRANSPORT = "transport";
    protected static final String TTL = "ttl";
    protected static final String UDP = "udp";
    protected static final String USER = "user";
    protected static final long serialVersionUID = 6149926203633320729L;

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
    public boolean equals(Object obj) {
        if (!getClass().equals(obj.getClass())) {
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
                            } else if (field2.get(obj) != field.get(this)) {
                                if (field.get(this) == null && field2.get(obj) != null) {
                                    return false;
                                }
                                if ((field2.get(obj) == null && field.get(obj) != null) || !field.get(this).equals(field2.get(obj))) {
                                    return false;
                                }
                            }
                        } catch (IllegalAccessException e2) {
                            InternalErrorHandler.handleException(e2);
                        }
                    }
                }
            }
            if (cls3.equals(NetObject.class)) {
                return true;
            }
            cls3 = cls3.getSuperclass();
            cls2 = cls2.getSuperclass();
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
        Class<?> cls = obj.getClass();
        Class<?> cls2 = getClass();
        Class<?> cls3 = cls;
        while (true) {
            Field[] declaredFields = cls2.getDeclaredFields();
            Field[] declaredFields2 = cls3.getDeclaredFields();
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
                                                if (((String) obj4).equals("")) {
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
                                    if (GenericObject.isMySubclass(obj3.getClass()) && GenericObject.isMySubclass(obj4.getClass()) && obj3.getClass().equals(obj4.getClass()) && ((GenericObject) obj4).getMatcher() != null) {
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
            if (cls2.equals(NetObject.class)) {
                return true;
            }
            cls2 = cls2.getSuperclass();
            cls3 = cls3.getSuperclass();
        }
    }

    public String toString() {
        return encode();
    }
}
