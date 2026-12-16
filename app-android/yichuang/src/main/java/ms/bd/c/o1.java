package ms.bd.c;

import android.content.Context;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import ms.bd.c.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class o1 extends b.a {
    @Override // ms.bd.c.b.a
    public Object a(int i, long j, String str, Object obj) {
        Object obj2;
        Object[] objArr = (Object[]) obj;
        int i2 = (int) j;
        String str2 = (String) ZeusTransformUtils.preCheckCast(objArr[0], String.class, "com.byted.broadcast.lite");
        String str3 = (String) ZeusTransformUtils.preCheckCast(objArr[1], String.class, "com.byted.broadcast.lite");
        if (i2 != 0) {
            if (i2 == 1) {
                Class forName = ZeusTransformUtils.forName(str2, "com.byted.broadcast.lite");
                Field declaredField = forName.getDeclaredField(str3);
                if (declaredField.getType() == String.class) {
                    declaredField.setAccessible(true);
                    obj2 = declaredField.get(forName);
                }
            }
            return null;
        }
        Class forName2 = ZeusTransformUtils.forName(str2, "com.byted.broadcast.lite");
        Method declaredMethod = forName2.getDeclaredMethod(str3, new Class[0]);
        obj2 = i == 1 ? declaredMethod.invoke(forName2, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.a().b(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) : declaredMethod.invoke(forName2, new Object[0]);
        return (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite");
    }
}
