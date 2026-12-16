package q.a.b.i;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import org.greenrobot.greendao.DaoException;
import org.greenrobot.greendao.identityscope.IdentityScopeType;
import q.a.b.f;

/* compiled from: DaoConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class a implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public final q.a.b.g.a f85613a;

    /* renamed from: b, reason: collision with root package name */
    public final String f85614b;

    /* renamed from: c, reason: collision with root package name */
    public final f[] f85615c;

    /* renamed from: d, reason: collision with root package name */
    public final String[] f85616d;

    /* renamed from: e, reason: collision with root package name */
    public final String[] f85617e;

    /* renamed from: f, reason: collision with root package name */
    public final String[] f85618f;

    /* renamed from: g, reason: collision with root package name */
    public final f f85619g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f85620h;

    /* renamed from: i, reason: collision with root package name */
    public final e f85621i;

    /* renamed from: j, reason: collision with root package name */
    public q.a.b.h.a<?, ?> f85622j;

    public a(q.a.b.g.a aVar, Class<? extends q.a.b.a<?, ?>> cls) {
        this.f85613a = aVar;
        try {
            this.f85614b = (String) cls.getField("TABLENAME").get(null);
            f[] e2 = e(cls);
            this.f85615c = e2;
            this.f85616d = new String[e2.length];
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            f fVar = null;
            for (int i2 = 0; i2 < e2.length; i2++) {
                f fVar2 = e2[i2];
                String str = fVar2.f85604e;
                this.f85616d[i2] = str;
                if (fVar2.f85603d) {
                    arrayList.add(str);
                    fVar = fVar2;
                } else {
                    arrayList2.add(str);
                }
            }
            this.f85618f = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
            String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
            this.f85617e = strArr;
            f fVar3 = strArr.length == 1 ? fVar : null;
            this.f85619g = fVar3;
            this.f85621i = new e(aVar, this.f85614b, this.f85616d, strArr);
            if (fVar3 == null) {
                this.f85620h = false;
            } else {
                Class<?> cls2 = fVar3.f85601b;
                this.f85620h = cls2.equals(Long.TYPE) || cls2.equals(Long.class) || cls2.equals(Integer.TYPE) || cls2.equals(Integer.class) || cls2.equals(Short.TYPE) || cls2.equals(Short.class) || cls2.equals(Byte.TYPE) || cls2.equals(Byte.class);
            }
        } catch (Exception e3) {
            throw new DaoException("Could not init DAOConfig", e3);
        }
    }

    public a(a aVar) {
        this.f85613a = aVar.f85613a;
        this.f85614b = aVar.f85614b;
        this.f85615c = aVar.f85615c;
        this.f85616d = aVar.f85616d;
        this.f85617e = aVar.f85617e;
        this.f85618f = aVar.f85618f;
        this.f85619g = aVar.f85619g;
        this.f85621i = aVar.f85621i;
        this.f85620h = aVar.f85620h;
    }

    public static f[] e(Class<? extends q.a.b.a<?, ?>> cls) {
        Field[] declaredFields = Class.forName(cls.getName() + "$Properties").getDeclaredFields();
        ArrayList arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if ((field.getModifiers() & 9) == 9) {
                Object obj = field.get(null);
                if (obj instanceof f) {
                    arrayList.add((f) obj);
                }
            }
        }
        f[] fVarArr = new f[arrayList.size()];
        Iterator iterator2 = arrayList.iterator2();
        while (iterator2.getHasNext()) {
            f fVar = (f) iterator2.next();
            int i2 = fVar.f85600a;
            if (fVarArr[i2] != null) {
                throw new DaoException("Duplicate property ordinals");
            }
            fVarArr[i2] = fVar;
        }
        return fVarArr;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public a clone() {
        return new a(this);
    }

    public q.a.b.h.a<?, ?> c() {
        return this.f85622j;
    }

    public void d(IdentityScopeType identityScopeType) {
        if (identityScopeType == IdentityScopeType.None) {
            this.f85622j = null;
            return;
        }
        if (identityScopeType != IdentityScopeType.Session) {
            throw new IllegalArgumentException("Unsupported type: " + ((Object) identityScopeType));
        }
        if (this.f85620h) {
            this.f85622j = new q.a.b.h.b();
        } else {
            this.f85622j = new q.a.b.h.c();
        }
    }
}
