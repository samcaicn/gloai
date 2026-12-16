package WV;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class OS extends MenuInflater {
    public static final Class[] e;
    public static final Class[] f;
    public final Object[] a;
    public final Object[] b;
    public final Context c;
    public Object d;

    static {
        Class[] clsArr = {Context.class};
        e = clsArr;
        f = clsArr;
    }

    public OS(Context context) {
        super(context);
        this.c = context;
        Object[] objArr = {context};
        this.a = objArr;
        this.b = objArr;
    }

    public static Object a(Object obj) {
        if (obj instanceof Activity) {
            return obj;
        }
        if (obj instanceof ContextWrapper) {
            return a(((ContextWrapper) obj).getBaseContext());
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v58 */
    public final void b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) {
        ?? r4;
        int i;
        XmlResourceParser xmlResourceParser2;
        boolean z;
        char charAt;
        char charAt2;
        boolean z2;
        ColorStateList colorStateList;
        int resourceId;
        NS ns = new NS(this, menu);
        int eventType = xmlResourceParser.getEventType();
        while (true) {
            r4 = 1;
            i = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlResourceParser.next();
                } else {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
            } else {
                eventType = xmlResourceParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z3 = false;
        boolean z4 = false;
        String str = null;
        while (!z3) {
            if (eventType != r4) {
                if (eventType != i) {
                    if (eventType == 3) {
                        String name2 = xmlResourceParser.getName();
                        if (z4 && name2.equals(str)) {
                            xmlResourceParser2 = xmlResourceParser;
                            z = r4;
                            z4 = false;
                            str = null;
                            eventType = xmlResourceParser2.next();
                            r4 = z;
                            i = 2;
                            z4 = z4;
                        } else if (name2.equals("group")) {
                            ns.b = 0;
                            ns.c = 0;
                            ns.d = 0;
                            ns.e = 0;
                            ns.f = r4;
                            ns.g = r4;
                        } else if (name2.equals("item")) {
                            if (!ns.h) {
                                ns.h = r4;
                                ns.b(ns.a.add(ns.b, ns.i, ns.j, ns.k));
                            }
                        } else if (name2.equals("menu")) {
                            xmlResourceParser2 = xmlResourceParser;
                            z = r4;
                            z3 = z;
                        }
                    }
                    xmlResourceParser2 = xmlResourceParser;
                    z = r4;
                } else {
                    if (!z4) {
                        String name3 = xmlResourceParser.getName();
                        boolean equals = name3.equals("group");
                        OS os = ns.D;
                        if (equals) {
                            TypedArray obtainStyledAttributes = os.c.obtainStyledAttributes(attributeSet, AbstractC0892dK.M);
                            ns.b = obtainStyledAttributes.getResourceId(r4, 0);
                            ns.c = obtainStyledAttributes.getInt(3, 0);
                            ns.d = obtainStyledAttributes.getInt(4, 0);
                            ns.e = obtainStyledAttributes.getInt(5, 0);
                            ns.f = obtainStyledAttributes.getBoolean(2, r4);
                            ns.g = obtainStyledAttributes.getBoolean(0, r4);
                            obtainStyledAttributes.recycle();
                        } else {
                            if (name3.equals("item")) {
                                Context context = os.c;
                                TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC0892dK.N);
                                ns.i = obtainStyledAttributes2.getResourceId(2, 0);
                                ns.j = (obtainStyledAttributes2.getInt(5, ns.c) & (-65536)) | (obtainStyledAttributes2.getInt(6, ns.d) & 65535);
                                ns.k = obtainStyledAttributes2.getText(7);
                                ns.l = obtainStyledAttributes2.getText(8);
                                ns.m = obtainStyledAttributes2.getResourceId(0, 0);
                                String string = obtainStyledAttributes2.getString(9);
                                if (string == null) {
                                    charAt = 0;
                                } else {
                                    charAt = string.charAt(0);
                                }
                                ns.n = charAt;
                                ns.o = obtainStyledAttributes2.getInt(16, 4096);
                                String string2 = obtainStyledAttributes2.getString(10);
                                if (string2 == null) {
                                    charAt2 = 0;
                                } else {
                                    charAt2 = string2.charAt(0);
                                }
                                ns.p = charAt2;
                                ns.q = obtainStyledAttributes2.getInt(20, 4096);
                                if (obtainStyledAttributes2.hasValue(11)) {
                                    ns.r = obtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                                } else {
                                    ns.r = ns.e;
                                }
                                ns.s = obtainStyledAttributes2.getBoolean(3, false);
                                ns.t = obtainStyledAttributes2.getBoolean(4, ns.f);
                                ns.u = obtainStyledAttributes2.getBoolean(1, ns.g);
                                ns.v = obtainStyledAttributes2.getInt(21, -1);
                                ns.y = obtainStyledAttributes2.getString(12);
                                ns.w = obtainStyledAttributes2.getResourceId(13, 0);
                                ns.x = obtainStyledAttributes2.getString(15);
                                String string3 = obtainStyledAttributes2.getString(14);
                                if (string3 != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2 && ns.w == 0 && ns.x == null) {
                                    if (ns.a(string3, f, os.b) != null) {
                                        throw new ClassCastException();
                                    }
                                } else if (z2) {
                                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                                }
                                ns.z = obtainStyledAttributes2.getText(17);
                                ns.A = obtainStyledAttributes2.getText(22);
                                if (obtainStyledAttributes2.hasValue(19)) {
                                    ns.C = AbstractC1880sk.b(obtainStyledAttributes2.getInt(19, -1), ns.C);
                                } else {
                                    ns.C = null;
                                }
                                if (obtainStyledAttributes2.hasValue(18)) {
                                    if (!obtainStyledAttributes2.hasValue(18) || (resourceId = obtainStyledAttributes2.getResourceId(18, 0)) == 0 || (colorStateList = AbstractC0810c3.a(context, resourceId)) == null) {
                                        colorStateList = obtainStyledAttributes2.getColorStateList(18);
                                    }
                                    ns.B = colorStateList;
                                } else {
                                    ns.B = null;
                                }
                                obtainStyledAttributes2.recycle();
                                ns.h = false;
                                xmlResourceParser2 = xmlResourceParser;
                                z = true;
                            } else if (name3.equals("menu")) {
                                z = true;
                                ns.h = true;
                                SubMenu addSubMenu = ns.a.addSubMenu(ns.b, ns.i, ns.j, ns.k);
                                ns.b(addSubMenu.getItem());
                                xmlResourceParser2 = xmlResourceParser;
                                b(xmlResourceParser2, attributeSet, addSubMenu);
                            } else {
                                xmlResourceParser2 = xmlResourceParser;
                                z = true;
                                str = name3;
                                z4 = true;
                            }
                            eventType = xmlResourceParser2.next();
                            r4 = z;
                            i = 2;
                            z4 = z4;
                        }
                    }
                    xmlResourceParser2 = xmlResourceParser;
                    z = r4;
                }
                eventType = xmlResourceParser2.next();
                r4 = z;
                i = 2;
                z4 = z4;
            } else {
                throw new RuntimeException("Unexpected end of document");
            }
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof CC)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        boolean z = false;
        try {
            try {
                xmlResourceParser = this.c.getResources().getLayout(i);
                AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser);
                if (menu instanceof CC) {
                    CC cc = (CC) menu;
                    if (!cc.m) {
                        cc.s();
                        z = true;
                    }
                }
                b(xmlResourceParser, asAttributeSet, menu);
                if (z) {
                    ((CC) menu).r();
                }
                xmlResourceParser.close();
            } catch (IOException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            } catch (XmlPullParserException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (z) {
                ((CC) menu).r();
            }
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            throw th;
        }
    }
}
