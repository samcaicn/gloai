package kotlinx.coroutines.internal;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* compiled from: LockFreeLinkedList.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\f\b\u0017\u0018\u00002\u00020C:\u0005JKLMNB\u0007¢\u0006\u0004\b\u0001\u0010\u0002J\u0019\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u00060\u0000j\u0002`\u0003¢\u0006\u0004\b\u0006\u0010\u0007J,\u0010\u000b\u001a\u00020\t2\n\u0010\u0004\u001a\u00060\u0000j\u0002`\u00032\u000e\b\u0004\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0086\b¢\u0006\u0004\b\u000b\u0010\fJ4\u0010\u000f\u001a\u00020\t2\n\u0010\u0004\u001a\u00060\u0000j\u0002`\u00032\u0016\u0010\u000e\u001a\u0012\u0012\b\u0012\u00060\u0000j\u0002`\u0003\u0012\u0004\u0012\u00020\t0\rH\u0086\b¢\u0006\u0004\b\u000f\u0010\u0010JD\u0010\u0011\u001a\u00020\t2\n\u0010\u0004\u001a\u00060\u0000j\u0002`\u00032\u0016\u0010\u000e\u001a\u0012\u0012\b\u0012\u00060\u0000j\u0002`\u0003\u0012\u0004\u0012\u00020\t0\r2\u000e\b\u0004\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0086\b¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0014\u001a\u00020\t2\n\u0010\u0004\u001a\u00060\u0000j\u0002`\u00032\n\u0010\u0013\u001a\u00060\u0000j\u0002`\u0003H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\t2\n\u0010\u0004\u001a\u00060\u0000j\u0002`\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\"\u0010\u001a\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0082\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d\"\f\b\u0000\u0010\u001c*\u00060\u0000j\u0002`\u00032\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\f\u0012\b\u0012\u00060\u0000j\u0002`\u00030 ¢\u0006\u0004\b!\u0010\"J \u0010$\u001a\u00060\u0000j\u0002`\u00032\n\u0010#\u001a\u00060\u0000j\u0002`\u0003H\u0082\u0010¢\u0006\u0004\b$\u0010%J\u001b\u0010&\u001a\u00020\u00052\n\u0010\u0013\u001a\u00060\u0000j\u0002`\u0003H\u0002¢\u0006\u0004\b&\u0010\u0007J\r\u0010'\u001a\u00020\u0005¢\u0006\u0004\b'\u0010\u0002J\u000f\u0010(\u001a\u00020\u0005H\u0001¢\u0006\u0004\b(\u0010\u0002J,\u0010*\u001a\u00020)2\n\u0010\u0004\u001a\u00060\u0000j\u0002`\u00032\u000e\b\u0004\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0081\b¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0003H\u0014¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\tH\u0016¢\u0006\u0004\b.\u0010/J.\u00100\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u001c\u0018\u00012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\rH\u0086\b¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0003¢\u0006\u0004\b2\u0010-J\u0017\u00103\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0003H\u0001¢\u0006\u0004\b3\u0010-J\u000f\u00105\u001a\u000204H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J/\u0010<\u001a\u00020;2\n\u0010\u0004\u001a\u00060\u0000j\u0002`\u00032\n\u0010\u0013\u001a\u00060\u0000j\u0002`\u00032\u0006\u0010:\u001a\u00020)H\u0001¢\u0006\u0004\b<\u0010=J'\u0010A\u001a\u00020\u00052\n\u0010>\u001a\u00060\u0000j\u0002`\u00032\n\u0010\u0013\u001a\u00060\u0000j\u0002`\u0003H\u0000¢\u0006\u0004\b?\u0010@R\u0016\u0010B\u001a\u00020\t8V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010/R\u0013\u0010\u0013\u001a\u00020C8F@\u0006¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0017\u0010G\u001a\u00060\u0000j\u0002`\u00038F@\u0006¢\u0006\u0006\u001a\u0004\bF\u0010-R\u0017\u0010I\u001a\u00060\u0000j\u0002`\u00038F@\u0006¢\u0006\u0006\u001a\u0004\bH\u0010-¨\u0006O"}, d2 = {"Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "<init>", "()V", "Lkotlinx/coroutines/internal/Node;", "node", "", "addLast", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "Lkotlin/Function0;", "", "condition", "addLastIf", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlin/jvm/functions/Function0;)Z", "Lkotlin/Function1;", "predicate", "addLastIfPrev", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlin/jvm/functions/Function1;)Z", "addLastIfPrevAndIf", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Z", "next", "addNext", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Z", "addOneIfEmpty", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Z", "Lkotlinx/coroutines/internal/OpDescriptor;", "op", "correctPrev", "(Lkotlinx/coroutines/internal/OpDescriptor;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "T", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "describeAddLast", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc;", "describeRemoveFirst", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc;", "current", "findPrevNonRemoved", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "finishAdd", "helpRemove", "helpRemovePrev", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "makeCondAddOp", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "nextIfRemoved", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "remove", "()Z", "removeFirstIfIsInstanceOfOrPeekIf", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "removeFirstOrNull", "removeOrNext", "Lkotlinx/coroutines/internal/Removed;", "removed", "()Lkotlinx/coroutines/internal/Removed;", "", "toString", "()Ljava/lang/String;", "condAdd", "", "tryCondAddNext", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;)I", "prev", "validateNode$kotlinx_coroutines_core", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "validateNode", "isRemoved", "", "getNext", "()Ljava/lang/Object;", "getNextNode", "nextNode", "getPrevNode", "prevNode", "AbstractAtomicDesc", "AddLastDesc", "CondAddOp", "PrepareOp", "RemoveFirstDesc", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
/* renamed from: kotlinx.coroutines.internal.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class LockFreeLinkedListNode {
    volatile Object _next = this;
    volatile Object _prev = this;
    private volatile Object _removedRef = null;
    static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_next");

    /* renamed from: d, reason: collision with root package name */
    static final AtomicReferenceFieldUpdater f1743d = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_prev");
    private static final AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_removedRef");

    private final Removed i() {
        Removed removed = (Removed) ZeusTransformUtils.preCheckCast(this._removedRef, Removed.class, "com.byted.broadcast.lite");
        if (removed != null) {
            return removed;
        }
        Removed removed2 = new Removed(this);
        a.lazySet(this, removed2);
        return removed2;
    }

    /* compiled from: LockFreeLinkedList.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\b!\u0018\u00002\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0001B\u0011\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0002\u0010\u0005J\u001e\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u00060\u0002j\u0002`\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u0014\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "Lkotlinx/coroutines/internal/AtomicOp;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "newNode", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "oldNext", "complete", "", "affected", "failure", "", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
    /* renamed from: kotlinx.coroutines.internal.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static abstract class a extends AtomicOp<LockFreeLinkedListNode> {

        /* renamed from: d, reason: collision with root package name */
        public LockFreeLinkedListNode f1744d;

        /* renamed from: e, reason: collision with root package name */
        public final LockFreeLinkedListNode f1745e;

        @Override // kotlinx.coroutines.internal.AtomicOp
        public /* synthetic */ void a(LockFreeLinkedListNode lockFreeLinkedListNode, Object obj) {
            a2((LockFreeLinkedListNode) ZeusTransformUtils.preCheckCast(lockFreeLinkedListNode, LockFreeLinkedListNode.class, "com.byted.broadcast.lite"), obj);
        }

        public a(LockFreeLinkedListNode lockFreeLinkedListNode) {
            this.f1745e = lockFreeLinkedListNode;
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(LockFreeLinkedListNode lockFreeLinkedListNode, Object obj) {
            boolean z = obj == null;
            LockFreeLinkedListNode lockFreeLinkedListNode2 = z ? this.f1745e : this.f1744d;
            if (lockFreeLinkedListNode2 != null && LockFreeLinkedListNode.c.compareAndSet(lockFreeLinkedListNode, this, lockFreeLinkedListNode2) && z) {
                LockFreeLinkedListNode lockFreeLinkedListNode3 = this.f1745e;
                LockFreeLinkedListNode lockFreeLinkedListNode4 = this.f1744d;
                if (lockFreeLinkedListNode4 == null) {
                    kotlin.jvm.internal.l.a();
                }
                lockFreeLinkedListNode3.c(lockFreeLinkedListNode4);
            }
        }
    }

    public boolean d() {
        return ZeusTransformUtils.instanceOf(e(), Removed.class);
    }

    public final LockFreeLinkedListNode f() {
        return h.a(e());
    }

    public final LockFreeLinkedListNode g() {
        LockFreeLinkedListNode a2 = a((OpDescriptor) null);
        return a2 != null ? a2 : b((LockFreeLinkedListNode) ZeusTransformUtils.preCheckCast(this._prev, LockFreeLinkedListNode.class, "com.byted.broadcast.lite"));
    }

    private final LockFreeLinkedListNode b(LockFreeLinkedListNode lockFreeLinkedListNode) {
        while (lockFreeLinkedListNode.d()) {
            lockFreeLinkedListNode = (LockFreeLinkedListNode) ZeusTransformUtils.preCheckCast(lockFreeLinkedListNode._prev, LockFreeLinkedListNode.class, "com.byted.broadcast.lite");
        }
        return lockFreeLinkedListNode;
    }

    public final boolean a(LockFreeLinkedListNode lockFreeLinkedListNode) {
        f1743d.lazySet(lockFreeLinkedListNode, this);
        c.lazySet(lockFreeLinkedListNode, this);
        while (e() == ((LockFreeLinkedListNode) ZeusTransformUtils.preCheckCast(this, LockFreeLinkedListNode.class, "com.byted.broadcast.lite"))) {
            if (c.compareAndSet(this, this, lockFreeLinkedListNode)) {
                lockFreeLinkedListNode.c(this);
                return true;
            }
        }
        return false;
    }

    public final int a(LockFreeLinkedListNode lockFreeLinkedListNode, LockFreeLinkedListNode lockFreeLinkedListNode2, a aVar) {
        f1743d.lazySet(lockFreeLinkedListNode, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
        atomicReferenceFieldUpdater.lazySet(lockFreeLinkedListNode, lockFreeLinkedListNode2);
        aVar.f1744d = lockFreeLinkedListNode2;
        if (atomicReferenceFieldUpdater.compareAndSet(this, lockFreeLinkedListNode2, aVar)) {
            return aVar.c(this) == null ? 1 : 2;
        }
        return 0;
    }

    public boolean c() {
        return h() == null;
    }

    public final LockFreeLinkedListNode h() {
        Object e2;
        do {
            e2 = e();
            if (ZeusTransformUtils.instanceOf(e2, Removed.class)) {
                return ((Removed) ZeusTransformUtils.preCheckCast(e2, Removed.class, "com.byted.broadcast.lite")).a;
            }
            if (e2 == ((LockFreeLinkedListNode) ZeusTransformUtils.preCheckCast(this, LockFreeLinkedListNode.class, "com.byted.broadcast.lite"))) {
                return (LockFreeLinkedListNode) ZeusTransformUtils.preCheckCast(e2, LockFreeLinkedListNode.class, "com.byted.broadcast.lite");
            }
            if (e2 != null) {
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        } while (!c.compareAndSet(this, e2, ((LockFreeLinkedListNode) ZeusTransformUtils.preCheckCast(e2, LockFreeLinkedListNode.class, "com.byted.broadcast.lite")).i()));
        ((LockFreeLinkedListNode) ZeusTransformUtils.preCheckCast(e2, LockFreeLinkedListNode.class, "com.byted.broadcast.lite")).a((OpDescriptor) null);
        return null;
    }

    private final LockFreeLinkedListNode a(OpDescriptor opDescriptor) {
        while (true) {
            LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) ZeusTransformUtils.preCheckCast(this._prev, LockFreeLinkedListNode.class, "com.byted.broadcast.lite");
            LockFreeLinkedListNode lockFreeLinkedListNode2 = (LockFreeLinkedListNode) ZeusTransformUtils.preCheckCast(null, LockFreeLinkedListNode.class, "com.byted.broadcast.lite");
            LockFreeLinkedListNode lockFreeLinkedListNode3 = lockFreeLinkedListNode;
            while (true) {
                Object obj = lockFreeLinkedListNode3._next;
                if (obj == ((LockFreeLinkedListNode) ZeusTransformUtils.preCheckCast(this, LockFreeLinkedListNode.class, "com.byted.broadcast.lite"))) {
                    if (lockFreeLinkedListNode == lockFreeLinkedListNode3 || f1743d.compareAndSet(this, lockFreeLinkedListNode, lockFreeLinkedListNode3)) {
                        return lockFreeLinkedListNode3;
                    }
                } else {
                    if (d()) {
                        return null;
                    }
                    if (obj == opDescriptor) {
                        return lockFreeLinkedListNode3;
                    }
                    if (ZeusTransformUtils.instanceOf(obj, OpDescriptor.class)) {
                        if (opDescriptor != null && opDescriptor.a((OpDescriptor) ZeusTransformUtils.preCheckCast(obj, OpDescriptor.class, "com.byted.broadcast.lite"))) {
                            return null;
                        }
                        ((OpDescriptor) ZeusTransformUtils.preCheckCast(obj, OpDescriptor.class, "com.byted.broadcast.lite")).c(lockFreeLinkedListNode3);
                    } else {
                        if (ZeusTransformUtils.instanceOf(obj, Removed.class)) {
                            if (lockFreeLinkedListNode2 == null) {
                                lockFreeLinkedListNode3 = (LockFreeLinkedListNode) ZeusTransformUtils.preCheckCast(lockFreeLinkedListNode3._prev, LockFreeLinkedListNode.class, "com.byted.broadcast.lite");
                            } else {
                                if (!c.compareAndSet(lockFreeLinkedListNode2, lockFreeLinkedListNode3, ((Removed) ZeusTransformUtils.preCheckCast(obj, Removed.class, "com.byted.broadcast.lite")).a)) {
                                    break;
                                }
                                lockFreeLinkedListNode3 = (LockFreeLinkedListNode) ZeusTransformUtils.preCheckCast(null, LockFreeLinkedListNode.class, "com.byted.broadcast.lite");
                            }
                        } else {
                            if (obj == null) {
                                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
                            }
                            lockFreeLinkedListNode2 = (LockFreeLinkedListNode) ZeusTransformUtils.preCheckCast(obj, LockFreeLinkedListNode.class, "com.byted.broadcast.lite");
                        }
                        LockFreeLinkedListNode lockFreeLinkedListNode4 = lockFreeLinkedListNode3;
                        lockFreeLinkedListNode3 = lockFreeLinkedListNode2;
                        lockFreeLinkedListNode2 = lockFreeLinkedListNode4;
                    }
                }
            }
        }
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + Integer.toHexString(System.identityHashCode(this));
    }

    public final Object e() {
        while (true) {
            Object obj = this._next;
            if (!ZeusTransformUtils.instanceOf(obj, OpDescriptor.class)) {
                return obj;
            }
            ((OpDescriptor) ZeusTransformUtils.preCheckCast(obj, OpDescriptor.class, "com.byted.broadcast.lite")).c(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(LockFreeLinkedListNode lockFreeLinkedListNode) {
        LockFreeLinkedListNode lockFreeLinkedListNode2;
        do {
            lockFreeLinkedListNode2 = (LockFreeLinkedListNode) ZeusTransformUtils.preCheckCast(lockFreeLinkedListNode._prev, LockFreeLinkedListNode.class, "com.byted.broadcast.lite");
            if (e() != lockFreeLinkedListNode) {
                return;
            }
        } while (!f1743d.compareAndSet(lockFreeLinkedListNode, lockFreeLinkedListNode2, this));
        if (d()) {
            lockFreeLinkedListNode.a((OpDescriptor) null);
        }
    }
}
