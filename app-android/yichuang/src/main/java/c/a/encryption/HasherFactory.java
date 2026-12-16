package c.a.encryption;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;

/* compiled from: Hasher.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bø\u0001\u0000¢\u0006\u0002\u0010\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lbytekn/foundation/encryption/HasherFactory;", "", "create", "Lkotlin/Function0;", "Lbytekn/foundation/encryption/Hasher;", "(Lkotlin/jvm/functions/Function0;)V", "getCreate", "()Lkotlin/jvm/functions/Function0;", "digest", "Lbytekn/foundation/encryption/Hash;", "data", "", "([B)[B", "kn_common_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.c.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class HasherFactory {

    /* renamed from: a, reason: collision with root package name */
    private final Function0<Hasher> f242a;

    public HasherFactory(Function0<? extends Hasher> function0) {
        Function0<Hasher> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        l.d(function02, "create");
        this.f242a = function02;
    }

    public final byte[] a(byte[] bArr) {
        l.d(bArr, "data");
        Object invoke = this.f242a.invoke();
        ((Hasher) ZeusTransformUtils.preCheckCast(invoke, Hasher.class, "com.byted.broadcast.lite")).update(bArr, 0, bArr.length);
        return ((Hasher) ZeusTransformUtils.preCheckCast(invoke, Hasher.class, "com.byted.broadcast.lite")).b();
    }
}
