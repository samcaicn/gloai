package kotlin.collections;

import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ReversedViews.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J\u001d\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000eJ\b\u0010\u000f\u001a\u00020\u000bH\u0016J\u0016\u0010\u0010\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0002\u0010\u0011J\u0015\u0010\u0012\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\u0011J\u001e\u0010\u0013\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0014R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0015"}, d2 = {"Lkotlin/collections/ReversedList;", "T", "Lkotlin/collections/AbstractMutableList;", "delegate", "", "(Ljava/util/List;)V", "size", "", "getSize", "()I", "add", "", "index", "element", "(ILjava/lang/Object;)V", "clear", MonitorConstants.CONNECT_TYPE_GET, "(I)Ljava/lang/Object;", "removeAt", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* renamed from: kotlin.collections.aq, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class ReversedList<T> extends AbstractMutableList<T> {
    private final List<T> a;

    public ReversedList(List<T> list) {
        List<T> delegate = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.e(delegate, "delegate");
        this.a = delegate;
    }

    @Override // kotlin.collections.AbstractMutableList
    public int a() {
        return this.a.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int index) {
        int c;
        List<T> list = this.a;
        c = aa.c((List) ZeusTransformUtils.wrapperContextForParams((List) ZeusTransformUtils.preCheckCast(this, List.class, "com.byted.broadcast.lite"), List.class, "com.byted.broadcast.lite"), index);
        return list.get(c);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.a.clear();
    }

    @Override // kotlin.collections.AbstractMutableList
    public T a(int i) {
        int c;
        List<T> list = this.a;
        c = aa.c((List) ZeusTransformUtils.wrapperContextForParams((List) ZeusTransformUtils.preCheckCast(this, List.class, "com.byted.broadcast.lite"), List.class, "com.byted.broadcast.lite"), i);
        return list.remove(c);
    }

    @Override // java.util.AbstractList, java.util.List
    public T set(int index, T element) {
        int c;
        List<T> list = this.a;
        c = aa.c((List) ZeusTransformUtils.wrapperContextForParams((List) ZeusTransformUtils.preCheckCast(this, List.class, "com.byted.broadcast.lite"), List.class, "com.byted.broadcast.lite"), index);
        return list.set(c, element);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int index, T element) {
        int d2;
        List<T> list = this.a;
        d2 = aa.d((List) ZeusTransformUtils.wrapperContextForParams((List) ZeusTransformUtils.preCheckCast(this, List.class, "com.byted.broadcast.lite"), List.class, "com.byted.broadcast.lite"), index);
        list.add(d2, element);
    }
}
