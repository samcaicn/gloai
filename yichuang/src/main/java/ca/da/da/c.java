package ca.da.da;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import ca.da.da.n;
import ca.da.da.v;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BaseOaidImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class c<SERVICE> implements n {

    /* renamed from: a, reason: collision with root package name */
    public final String f400a;

    /* renamed from: b, reason: collision with root package name */
    public b<Boolean> f401b = new a();

    /* compiled from: BaseOaidImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class a extends b<Boolean> {
        public a() {
        }

        @Override // ca.da.da.b
        public Boolean a(Object[] objArr) {
            return Boolean.valueOf(ca.da.ca.ha.b.a((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, "com.byted.broadcast.lite"), c.this.f400a));
        }
    }

    public c(String str) {
        this.f400a = str;
    }

    @Override // ca.da.da.n
    public n.a a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        String str = (String) ZeusTransformUtils.preCheckCast(new v(context2, c(context2), a()).a(), String.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        n.a aVar = new n.a();
        aVar.f417a = str;
        return aVar;
    }

    public abstract v.b<SERVICE, String> a();

    @Override // ca.da.da.n
    public boolean b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return false;
        }
        return ((Boolean) ZeusTransformUtils.preCheckCast(this.f401b.b(context2), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    public abstract Intent c(Context context);
}
