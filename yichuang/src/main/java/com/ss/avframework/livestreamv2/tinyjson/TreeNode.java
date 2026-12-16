package com.ss.avframework.livestreamv2.tinyjson;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: definition.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u000b\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B3\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000\u0006¢\u0006\u0002\u0010\u0007R\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0003\u001a\u00028\u0000X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/ss/avframework/livestreamv2/tinyjson/TreeNode;", "T", "", "data", "parent", "children", "", "(Ljava/lang/Object;Lcom/ss/avframework/livestreamv2/tinyjson/TreeNode;Ljava/util/List;)V", "getChildren", "()Ljava/util/List;", "getData", "()Ljava/lang/Object;", "setData", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "getParent", "()Lcom/ss/avframework/livestreamv2/tinyjson/TreeNode;", "velive_release"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.ss.avframework.livestreamv2.tinyjson.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class TreeNode<T> {
    private T a;
    private final TreeNode<T> b;
    private final List<TreeNode<T>> c;

    public TreeNode(T data, TreeNode<T> treeNode, List<TreeNode<T>> list) {
        List<TreeNode<T>> children = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.e(data, "data");
        l.e(children, "children");
        this.a = data;
        this.b = treeNode;
        this.c = children;
    }

    public final T a() {
        return this.a;
    }

    public final TreeNode<T> b() {
        return this.b;
    }

    public /* synthetic */ TreeNode(Object obj, TreeNode treeNode, List list, int i, kotlin.jvm.internal.g gVar) {
        this(obj, treeNode, (i & 4) != 0 ? (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    public final List<TreeNode<T>> c() {
        return this.c;
    }
}
