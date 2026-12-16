package gov.nist.core;

import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import java.io.Serializable;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public abstract class GenericObjectList extends LinkedList<GenericObject> implements Serializable, Cloneable {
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
    protected int indentation;
    protected String listName;
    protected Class<?> myClass;
    private ListIterator<? extends GenericObject> myListIterator;
    protected String separator;
    private String stringRep;

    /* JADX INFO: Access modifiers changed from: protected */
    public GenericObjectList() {
        this.listName = null;
        this.stringRep = "";
        this.separator = ";";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public GenericObjectList(String str) {
        this();
        this.listName = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public GenericObjectList(String str, Class cls) {
        this(str);
        this.myClass = cls;
    }

    protected GenericObjectList(String str, String str2) {
        this(str);
        try {
            this.myClass = Class.forName(str2);
        } catch (ClassNotFoundException e2) {
            InternalErrorHandler.handleException(e2);
        }
    }

    protected static boolean isCloneable(Object obj) {
        return obj instanceof Cloneable;
    }

    public static boolean isMySubclass(Class<?> cls) {
        return GenericObjectList.class.isAssignableFrom(cls);
    }

    private void sprint(String str) {
        if (str == null) {
            this.stringRep += getIndentation();
            this.stringRep += "<null>\n";
            return;
        }
        if (str.compareTo("}") == 0 || str.compareTo(NavigationBarInflaterView.SIZE_MOD_END) == 0) {
            this.indentation--;
        }
        this.stringRep += getIndentation();
        this.stringRep += str;
        this.stringRep += "\n";
        if (str.compareTo("{") == 0 || str.compareTo(NavigationBarInflaterView.SIZE_MOD_START) == 0) {
            this.indentation++;
        }
    }

    @Override // java.util.LinkedList, java.util.List, java.util.SequencedCollection
    public void addFirst(GenericObject genericObject) {
        if (this.myClass == null) {
            this.myClass = genericObject.getClass();
        } else {
            super.addFirst((GenericObjectList) genericObject);
        }
    }

    @Override // java.util.LinkedList
    public Object clone() {
        GenericObjectList genericObjectList = (GenericObjectList) super.clone();
        ListIterator<GenericObject> listIterator = genericObjectList.listIterator();
        while (listIterator.getHasNext()) {
            listIterator.set((GenericObject) listIterator.next().clone());
        }
        return genericObjectList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void concatenate(GenericObjectList genericObjectList) {
        concatenate(genericObjectList, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void concatenate(GenericObjectList genericObjectList, boolean z) {
        if (z) {
            addAll(0, genericObjectList);
        } else {
            addAll(genericObjectList);
        }
    }

    public String debugDump() {
        this.stringRep = "";
        GenericObject first = first();
        if (first == null) {
            return "<null>";
        }
        sprint("listName:");
        sprint(this.listName);
        sprint("{");
        while (first != null) {
            sprint(NavigationBarInflaterView.SIZE_MOD_START);
            sprint(first.debugDump(this.indentation));
            first = next();
            sprint(NavigationBarInflaterView.SIZE_MOD_END);
        }
        sprint("}");
        return this.stringRep;
    }

    public String debugDump(int i2) {
        int i3 = this.indentation;
        this.indentation = i2;
        String debugDump = debugDump();
        this.indentation = i3;
        return debugDump;
    }

    public String encode() {
        if (isEmpty()) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        ListIterator<GenericObject> listIterator = listIterator();
        if (listIterator.getHasNext()) {
            while (true) {
                GenericObject next = listIterator.next();
                if (next instanceof GenericObject) {
                    stringBuffer.append(next.encode());
                } else {
                    stringBuffer.append(next.toString());
                }
                if (!listIterator.getHasNext()) {
                    break;
                }
                stringBuffer.append(this.separator);
            }
        }
        return stringBuffer.toString();
    }

    @Override // java.util.AbstractList, java.util.Collection
    public boolean equals(Object obj) {
        if (obj == null || !getClass().equals(obj.getClass())) {
            return false;
        }
        GenericObjectList genericObjectList = (GenericObjectList) obj;
        if (size() != genericObjectList.size()) {
            return false;
        }
        ListIterator<GenericObject> listIterator = listIterator();
        while (listIterator.getHasNext()) {
            do {
                try {
                } catch (NoSuchElementException e2) {
                    return false;
                }
            } while (!listIterator.next().equals(genericObjectList.listIterator().next()));
        }
        ListIterator<GenericObject> listIterator2 = genericObjectList.listIterator();
        while (listIterator2.getHasNext()) {
            do {
                try {
                } catch (NoSuchElementException e3) {
                    return false;
                }
            } while (!listIterator2.next().equals(listIterator().next()));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public GenericObject first() {
        this.myListIterator = listIterator(0);
        try {
            return this.myListIterator.next();
        } catch (NoSuchElementException e2) {
            return null;
        }
    }

    protected String getIndentation() {
        char[] cArr = new char[this.indentation];
        Arrays.fill(cArr, ' ');
        return new String(cArr);
    }

    @Override // java.util.AbstractList, java.util.Collection
    public int hashCode() {
        return 42;
    }

    public boolean match(Object obj) {
        if (!getClass().equals(obj.getClass())) {
            return false;
        }
        ListIterator<GenericObject> listIterator = ((GenericObjectList) obj).listIterator();
        if (!listIterator.getHasNext()) {
            return true;
        }
        GenericObject next = listIterator.next();
        ListIterator<GenericObject> listIterator2 = listIterator();
        while (listIterator2.getHasNext()) {
            Cloneable next2 = listIterator2.next();
            if (next2 instanceof GenericObject) {
                System.out.println("Trying to match  = " + ((GenericObject) next2).encode());
            }
            if (GenericObject.isMySubclass(next2.getClass()) && ((GenericObject) next2).match(next)) {
                return true;
            }
            if (isMySubclass(next2.getClass()) && ((GenericObjectList) next2).match(next)) {
                return true;
            }
        }
        System.out.println(next.encode());
        return false;
    }

    public void mergeObjects(GenericObjectList genericObjectList) {
        if (genericObjectList == null) {
            return;
        }
        ListIterator<GenericObject> listIterator = listIterator();
        ListIterator<GenericObject> listIterator2 = genericObjectList.listIterator();
        while (listIterator.getHasNext()) {
            GenericObject next = listIterator.next();
            while (listIterator2.getHasNext()) {
                next.merge(listIterator2.next());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public GenericObject next() {
        if (this.myListIterator == null) {
            this.myListIterator = listIterator(0);
        }
        try {
            return this.myListIterator.next();
        } catch (NoSuchElementException e2) {
            this.myListIterator = null;
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public GenericObject next(ListIterator listIterator) {
        try {
            return (GenericObject) listIterator.next();
        } catch (NoSuchElementException e2) {
            return null;
        }
    }

    public void setMyClass(Class cls) {
        this.myClass = cls;
    }

    public void setSeparator(String str) {
        this.separator = str;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return encode();
    }
}
