package kotlinx.coroutines;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.internal.LockFreeLinkedListHead;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.OpDescriptor;
import kotlinx.coroutines.internal.Symbol;
import org.chromium.wschannel.WsClientConstants;

/* compiled from: JobSupport.kt */
@Deprecated(level = DeprecationLevel.ERROR, message = "This is internal API and may be removed in the future releases")
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0001\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0017\u0018\u00002\u00020X2\u00020\u00172\u00030\u0081\u00012\u00030Å\u0001:\u0006Ô\u0001Õ\u0001Ö\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u0005H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u001dJ\u0019\u0010!\u001a\u00020\u00012\b\u0010 \u001a\u0004\u0018\u00010\rH\u0017¢\u0006\u0004\b!\u0010\"J\u001f\u0010!\u001a\u00020\u00112\u000e\u0010 \u001a\n\u0018\u00010#j\u0004\u0018\u0001`$H\u0016¢\u0006\u0004\b!\u0010%J\u0017\u0010&\u001a\u00020\u00012\b\u0010 \u001a\u0004\u0018\u00010\r¢\u0006\u0004\b&\u0010\"J\u0019\u0010)\u001a\u00020\u00012\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b*\u0010+J\u001b\u0010,\u001a\u0004\u0018\u00010\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\b.\u0010\"J\u000f\u00100\u001a\u00020/H\u0014¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b2\u0010\"J!\u00105\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b5\u00106J)\u0010;\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u0002072\u0006\u00109\u001a\u0002082\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b;\u0010<J\u0019\u0010=\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b=\u0010>J(\u0010C\u001a\u00020@2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010/2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\rH\u0080\b¢\u0006\u0004\bA\u0010BJ#\u0010D\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u0002072\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\bD\u0010EJ\u0019\u0010F\u001a\u0004\u0018\u0001082\u0006\u0010\u0014\u001a\u000203H\u0002¢\u0006\u0004\bF\u0010GJ\u0011\u0010H\u001a\u00060#j\u0002`$¢\u0006\u0004\bH\u0010IJ\u0013\u0010J\u001a\u00060#j\u0002`$H\u0016¢\u0006\u0004\bJ\u0010IJ\u0011\u0010M\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\bK\u0010LJ\u000f\u0010N\u001a\u0004\u0018\u00010\r¢\u0006\u0004\bN\u0010OJ'\u0010P\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0014\u001a\u0002072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0002¢\u0006\u0004\bP\u0010QJ\u0019\u0010R\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0014\u001a\u000203H\u0002¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020\u00012\u0006\u0010T\u001a\u00020\rH\u0014¢\u0006\u0004\bU\u0010\"J\u0017\u0010W\u001a\u00020\u00112\u0006\u0010T\u001a\u00020\rH\u0010¢\u0006\u0004\bV\u0010+J\u0019\u0010\\\u001a\u00020\u00112\b\u0010Y\u001a\u0004\u0018\u00010XH\u0000¢\u0006\u0004\bZ\u0010[JF\u0010e\u001a\u00020d2\u0006\u0010]\u001a\u00020\u00012\u0006\u0010^\u001a\u00020\u00012'\u0010c\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b`\u0012\b\ba\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00110_j\u0002`b¢\u0006\u0004\be\u0010fJ6\u0010e\u001a\u00020d2'\u0010c\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b`\u0012\b\ba\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00110_j\u0002`b¢\u0006\u0004\be\u0010gJ\u0013\u0010h\u001a\u00020\u0011H\u0086@ø\u0001\u0000¢\u0006\u0004\bh\u0010\u001dJ\u000f\u0010i\u001a\u00020\u0001H\u0002¢\u0006\u0004\bi\u0010jJ\u0013\u0010k\u001a\u00020\u0011H\u0082@ø\u0001\u0000¢\u0006\u0004\bk\u0010\u001dJ&\u0010n\u001a\u00020m2\u0014\u0010l\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00110_H\u0082\b¢\u0006\u0004\bn\u0010oJ\u001b\u0010p\u001a\u0004\u0018\u00010\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\bp\u0010-J\u0019\u0010r\u001a\u00020\u00012\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\bq\u0010(J\u001b\u0010t\u001a\u0004\u0018\u00010\u00052\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\bs\u0010-JD\u0010u\u001a\u0006\u0012\u0002\b\u00030\t2'\u0010c\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b`\u0012\b\ba\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00110_j\u0002`b2\u0006\u0010]\u001a\u00020\u0001H\u0002¢\u0006\u0004\bu\u0010vJ\u000f\u0010x\u001a\u00020/H\u0010¢\u0006\u0004\bw\u00101J\u001f\u0010y\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\by\u0010zJ2\u0010|\u001a\u00020\u0011\"\u000e\b\u0000\u0010{\u0018\u0001*\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\b\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\rH\u0082\b¢\u0006\u0004\b|\u0010zJ\u0019\u0010]\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b]\u0010+J\u0019\u0010}\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b}\u0010\u0016J\u0010\u0010\u0080\u0001\u001a\u00020\u0011H\u0010¢\u0006\u0004\b~\u0010\u007fJ\u001a\u0010\u0083\u0001\u001a\u00020\u00112\b\u0010\u0082\u0001\u001a\u00030\u0081\u0001¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u001b\u0010\u0086\u0001\u001a\u00020\u00112\u0007\u0010\u0014\u001a\u00030\u0085\u0001H\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u001e\u0010\u0088\u0001\u001a\u00020\u00112\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\tH\u0002¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001JI\u0010\u008e\u0001\u001a\u00020\u0011\"\u0005\b\u0000\u0010\u008a\u00012\u000e\u0010\u008c\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u008b\u00012\u001d\u0010l\u001a\u0019\b\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00000\u008d\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050_ø\u0001\u0000¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001JX\u0010\u0093\u0001\u001a\u00020\u0011\"\u0004\b\u0000\u0010{\"\u0005\b\u0001\u0010\u008a\u00012\u000e\u0010\u008c\u0001\u001a\t\u0012\u0004\u0012\u00028\u00010\u008b\u00012$\u0010l\u001a \b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00010\u008d\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0090\u0001H\u0000ø\u0001\u0000¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u001e\u0010\u0095\u0001\u001a\u00020\u00112\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0000¢\u0006\u0006\b\u0094\u0001\u0010\u0089\u0001JX\u0010\u0097\u0001\u001a\u00020\u0011\"\u0004\b\u0000\u0010{\"\u0005\b\u0001\u0010\u008a\u00012\u000e\u0010\u008c\u0001\u001a\t\u0012\u0004\u0012\u00028\u00010\u008b\u00012$\u0010l\u001a \b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00010\u008d\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0090\u0001H\u0000ø\u0001\u0000¢\u0006\u0006\b\u0096\u0001\u0010\u0092\u0001J\u000f\u0010\u0098\u0001\u001a\u00020\u0001¢\u0006\u0005\b\u0098\u0001\u0010jJ\u001d\u0010\u009a\u0001\u001a\u00030\u0099\u00012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u001c\u0010\u009c\u0001\u001a\u00020/2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u0011\u0010\u009e\u0001\u001a\u00020/H\u0007¢\u0006\u0005\b\u009e\u0001\u00101J\u0011\u0010\u009f\u0001\u001a\u00020/H\u0016¢\u0006\u0005\b\u009f\u0001\u00101J$\u0010 \u0001\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0006\b \u0001\u0010¡\u0001J\"\u0010¢\u0001\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u0002032\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0006\b¢\u0001\u0010£\u0001J(\u0010¤\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0006\b¤\u0001\u0010¥\u0001J&\u0010¦\u0001\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u0002032\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0006\b¦\u0001\u0010§\u0001J-\u0010¨\u0001\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u0002072\u0006\u0010\u0018\u001a\u0002082\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0082\u0010¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0019\u0010«\u0001\u001a\u0004\u0018\u000108*\u00030ª\u0001H\u0002¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u001f\u0010\u00ad\u0001\u001a\u00020\u0011*\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0005\b\u00ad\u0001\u0010zJ&\u0010®\u0001\u001a\u00060#j\u0002`$*\u00020\r2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010/H\u0004¢\u0006\u0006\b®\u0001\u0010¯\u0001R\u001d\u0010³\u0001\u001a\t\u0012\u0004\u0012\u00020X0°\u00018F@\u0006¢\u0006\b\u001a\u0006\b±\u0001\u0010²\u0001R\u001a\u0010µ\u0001\u001a\u0004\u0018\u00010\r8D@\u0004X\u0084\u0004¢\u0006\u0007\u001a\u0005\b´\u0001\u0010OR\u0018\u0010·\u0001\u001a\u00020\u00018D@\u0004X\u0084\u0004¢\u0006\u0007\u001a\u0005\b¶\u0001\u0010jR\u0018\u0010¹\u0001\u001a\u00020\u00018P@\u0010X\u0090\u0004¢\u0006\u0007\u001a\u0005\b¸\u0001\u0010jR\u0018\u0010º\u0001\u001a\u00020\u00018V@\u0016X\u0096\u0004¢\u0006\u0007\u001a\u0005\bº\u0001\u0010jR\u0015\u0010»\u0001\u001a\u00020\u00018F@\u0006¢\u0006\u0007\u001a\u0005\b»\u0001\u0010jR\u0015\u0010¼\u0001\u001a\u00020\u00018F@\u0006¢\u0006\u0007\u001a\u0005\b¼\u0001\u0010jR\u0015\u0010½\u0001\u001a\u00020\u00018F@\u0006¢\u0006\u0007\u001a\u0005\b½\u0001\u0010jR\u0018\u0010¾\u0001\u001a\u00020\u00018T@\u0014X\u0094\u0004¢\u0006\u0007\u001a\u0005\b¾\u0001\u0010jR\u001b\u0010Â\u0001\u001a\u0007\u0012\u0002\b\u00030¿\u00018F@\u0006¢\u0006\b\u001a\u0006\bÀ\u0001\u0010Á\u0001R\u0018\u0010Ä\u0001\u001a\u00020\u00018P@\u0010X\u0090\u0004¢\u0006\u0007\u001a\u0005\bÃ\u0001\u0010jR\u0017\u0010È\u0001\u001a\u00030Å\u00018F@\u0006¢\u0006\b\u001a\u0006\bÆ\u0001\u0010Ç\u0001R.\u0010Î\u0001\u001a\u0004\u0018\u00010\u00192\t\u0010É\u0001\u001a\u0004\u0018\u00010\u00198@@@X\u0080\u000e¢\u0006\u0010\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0006\bÌ\u0001\u0010Í\u0001R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00058@@\u0000X\u0080\u0004¢\u0006\u0007\u001a\u0005\bÏ\u0001\u0010LR \u0010Ñ\u0001\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010\u00058B@\u0002X\u0082\u0004¢\u0006\u0007\u001a\u0005\bÐ\u0001\u0010>R\u001d\u0010Ò\u0001\u001a\u00020\u0001*\u0002038B@\u0002X\u0082\u0004¢\u0006\b\u001a\u0006\bÒ\u0001\u0010Ó\u0001\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006×\u0001"}, d2 = {"Lkotlinx/coroutines/JobSupport;", "", "active", "<init>", "(Z)V", "", "expect", "Lkotlinx/coroutines/NodeList;", "list", "Lkotlinx/coroutines/JobNode;", "node", "addLastAtomic", "(Ljava/lang/Object;Lkotlinx/coroutines/NodeList;Lkotlinx/coroutines/JobNode;)Z", "", "rootCause", "", "exceptions", "", "addSuppressedExceptions", "(Ljava/lang/Throwable;Ljava/util/List;)V", WsClientConstants.KEY_CONNECTION_STATE, "afterCompletion", "(Ljava/lang/Object;)V", "Lkotlinx/coroutines/ChildJob;", "child", "Lkotlinx/coroutines/ChildHandle;", "attachChild", "(Lkotlinx/coroutines/ChildJob;)Lkotlinx/coroutines/ChildHandle;", "awaitInternal$kotlinx_coroutines_core", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitInternal", "awaitSuspend", "cause", "cancel", "(Ljava/lang/Throwable;)Z", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "(Ljava/util/concurrent/CancellationException;)V", "cancelCoroutine", "cancelImpl$kotlinx_coroutines_core", "(Ljava/lang/Object;)Z", "cancelImpl", "cancelInternal", "(Ljava/lang/Throwable;)V", "cancelMakeCompleting", "(Ljava/lang/Object;)Ljava/lang/Object;", "cancelParent", "", "cancellationExceptionMessage", "()Ljava/lang/String;", "childCancelled", "Lkotlinx/coroutines/Incomplete;", "update", "completeStateFinalization", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Object;)V", "Lkotlinx/coroutines/JobSupport$Finishing;", "Lkotlinx/coroutines/ChildHandleNode;", "lastChild", "proposedUpdate", "continueCompleting", "(Lkotlinx/coroutines/JobSupport$Finishing;Lkotlinx/coroutines/ChildHandleNode;Ljava/lang/Object;)V", "createCauseException", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "message", "Lkotlinx/coroutines/JobCancellationException;", "defaultCancellationException$kotlinx_coroutines_core", "(Ljava/lang/String;Ljava/lang/Throwable;)Lkotlinx/coroutines/JobCancellationException;", "defaultCancellationException", "finalizeFinishingState", "(Lkotlinx/coroutines/JobSupport$Finishing;Ljava/lang/Object;)Ljava/lang/Object;", "firstChild", "(Lkotlinx/coroutines/Incomplete;)Lkotlinx/coroutines/ChildHandleNode;", "getCancellationException", "()Ljava/util/concurrent/CancellationException;", "getChildJobCancellationCause", "getCompletedInternal$kotlinx_coroutines_core", "()Ljava/lang/Object;", "getCompletedInternal", "getCompletionExceptionOrNull", "()Ljava/lang/Throwable;", "getFinalRootCause", "(Lkotlinx/coroutines/JobSupport$Finishing;Ljava/util/List;)Ljava/lang/Throwable;", "getOrPromoteCancellingList", "(Lkotlinx/coroutines/Incomplete;)Lkotlinx/coroutines/NodeList;", "exception", "handleJobException", "handleOnCompletionException$kotlinx_coroutines_core", "handleOnCompletionException", "Lkotlinx/coroutines/Job;", "parent", "initParentJobInternal$kotlinx_coroutines_core", "(Lkotlinx/coroutines/Job;)V", "initParentJobInternal", "onCancelling", "invokeImmediately", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "Lkotlinx/coroutines/CompletionHandler;", "handler", "Lkotlinx/coroutines/DisposableHandle;", "invokeOnCompletion", "(ZZLkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;", "join", "joinInternal", "()Z", "joinSuspend", "block", "", "loopOnState", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Void;", "makeCancelling", "makeCompleting$kotlinx_coroutines_core", "makeCompleting", "makeCompletingOnce$kotlinx_coroutines_core", "makeCompletingOnce", "makeNode", "(Lkotlin/jvm/functions/Function1;Z)Lkotlinx/coroutines/JobNode;", "nameString$kotlinx_coroutines_core", "nameString", "notifyCancelling", "(Lkotlinx/coroutines/NodeList;Ljava/lang/Throwable;)V", "T", "notifyHandlers", "onCompletionInternal", "onStartInternal$kotlinx_coroutines_core", "()V", "onStartInternal", "Lkotlinx/coroutines/ParentJob;", "parentJob", "parentCancelled", "(Lkotlinx/coroutines/ParentJob;)V", "Lkotlinx/coroutines/Empty;", "promoteEmptyToNodeList", "(Lkotlinx/coroutines/Empty;)V", "promoteSingleToNodeList", "(Lkotlinx/coroutines/JobNode;)V", "R", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "Lkotlin/coroutines/Continuation;", "registerSelectClause0", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function2;", "registerSelectClause1Internal$kotlinx_coroutines_core", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;)V", "registerSelectClause1Internal", "removeNode$kotlinx_coroutines_core", "removeNode", "selectAwaitCompletion$kotlinx_coroutines_core", "selectAwaitCompletion", "start", "", "startInternal", "(Ljava/lang/Object;)I", "stateString", "(Ljava/lang/Object;)Ljava/lang/String;", "toDebugString", "toString", "tryFinalizeSimpleState", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Object;)Z", "tryMakeCancelling", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Throwable;)Z", "tryMakeCompleting", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "tryMakeCompletingSlowPath", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Object;)Ljava/lang/Object;", "tryWaitForChild", "(Lkotlinx/coroutines/JobSupport$Finishing;Lkotlinx/coroutines/ChildHandleNode;Ljava/lang/Object;)Z", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "nextChild", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Lkotlinx/coroutines/ChildHandleNode;", "notifyCompletion", "toCancellationException", "(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/util/concurrent/CancellationException;", "Lkotlin/sequences/Sequence;", "getChildren", "()Lkotlin/sequences/Sequence;", "children", "getCompletionCause", "completionCause", "getCompletionCauseHandled", "completionCauseHandled", "getHandlesException$kotlinx_coroutines_core", "handlesException", "isActive", "isCancelled", "isCompleted", "isCompletedExceptionally", "isScopedCoroutine", "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "key", "getOnCancelComplete$kotlinx_coroutines_core", "onCancelComplete", "Lkotlinx/coroutines/selects/SelectClause0;", "getOnJoin", "()Lkotlinx/coroutines/selects/SelectClause0;", "onJoin", "value", "getParentHandle$kotlinx_coroutines_core", "()Lkotlinx/coroutines/ChildHandle;", "setParentHandle$kotlinx_coroutines_core", "(Lkotlinx/coroutines/ChildHandle;)V", "parentHandle", "getState$kotlinx_coroutines_core", "getExceptionOrNull", "exceptionOrNull", "isCancelling", "(Lkotlinx/coroutines/Incomplete;)Z", "AwaitContinuation", "ChildCompletion", "Finishing", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
/* renamed from: kotlinx.coroutines.bd, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class JobSupport implements Job, ParentJob, ChildJob {
    private static final AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(JobSupport.class, Object.class, "_state");
    private volatile Object _parentHandle;
    private volatile Object _state;

    public void b(Object obj) {
    }

    public void c(Throwable th) {
    }

    public void d(Object obj) {
    }

    public boolean d(Throwable th) {
        return false;
    }

    public void e() {
    }

    public String f() {
        return "Job was cancelled";
    }

    public boolean n() {
        return false;
    }

    public boolean p() {
        return false;
    }

    public boolean q() {
        return true;
    }

    public JobSupport(boolean z) {
        this._state = z ? be.f1741g : be.f1740f;
        this._parentHandle = null;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <R> R fold(R r, Function2<? super R, ? super CoroutineContext.b, ? extends R> function2) {
        return (R) Job.a.a(this, r, (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite"));
    }

    @Override // kotlin.coroutines.CoroutineContext.b, kotlin.coroutines.CoroutineContext
    public <E extends CoroutineContext.b> E get(CoroutineContext.c<E> cVar) {
        return (E) Job.a.a(this, (CoroutineContext.c) ZeusTransformUtils.wrapperContextForParams(cVar, CoroutineContext.c.class, "com.byted.broadcast.lite"));
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.c<?> cVar) {
        return Job.a.b(this, (CoroutineContext.c) ZeusTransformUtils.wrapperContextForParams(cVar, CoroutineContext.c.class, "com.byted.broadcast.lite"));
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return Job.a.a(this, (CoroutineContext) ZeusTransformUtils.wrapperContextForParams(coroutineContext, CoroutineContext.class, "com.byted.broadcast.lite"));
    }

    @Override // kotlin.coroutines.CoroutineContext.b
    public final CoroutineContext.c<?> getKey() {
        return (CoroutineContext.c) ZeusTransformUtils.preCheckCast(Job.b, CoroutineContext.c.class, "com.byted.broadcast.lite");
    }

    /* compiled from: LockFreeLinkedList.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H\u0016¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/internal/LockFreeLinkedListNode$makeCondAddOp$1", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "prepare", "", "affected", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
    /* renamed from: kotlinx.coroutines.bd$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class c extends LockFreeLinkedListNode.a {
        final /* synthetic */ LockFreeLinkedListNode a;
        final /* synthetic */ JobSupport b;
        final /* synthetic */ Object c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(LockFreeLinkedListNode lockFreeLinkedListNode, LockFreeLinkedListNode lockFreeLinkedListNode2, JobSupport jobSupport, Object obj) {
            super(lockFreeLinkedListNode2);
            this.a = lockFreeLinkedListNode;
            this.b = jobSupport;
            this.c = obj;
        }

        @Override // kotlinx.coroutines.internal.AtomicOp
        public /* synthetic */ Object a(LockFreeLinkedListNode lockFreeLinkedListNode) {
            return a2((LockFreeLinkedListNode) ZeusTransformUtils.preCheckCast(lockFreeLinkedListNode, LockFreeLinkedListNode.class, "com.byted.broadcast.lite"));
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public Object a2(LockFreeLinkedListNode lockFreeLinkedListNode) {
            if (this.b.l() == this.c) {
                return null;
            }
            return kotlinx.coroutines.internal.h.a();
        }
    }

    public final ChildHandle k() {
        return (ChildHandle) ZeusTransformUtils.preCheckCast(this._parentHandle, ChildHandle.class, "com.byted.broadcast.lite");
    }

    public final void a(ChildHandle childHandle) {
        this._parentHandle = (ChildHandle) ZeusTransformUtils.wrapperContextForParams(childHandle, ChildHandle.class, "com.byted.broadcast.lite");
    }

    public final void a(Job job) {
        Job job2 = (Job) ZeusTransformUtils.wrapperContextForParams(job, Job.class, "com.byted.broadcast.lite");
        if (ac.a()) {
            if (!(k() == null)) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new AssertionError(), Throwable.class, "com.byted.broadcast.lite"));
            }
        }
        if (job2 == null) {
            a((ChildHandle) ZeusTransformUtils.preCheckCast(NonDisposableHandle.a, ChildHandle.class, "com.byted.broadcast.lite"));
            return;
        }
        job2.j();
        ChildHandle a2 = job2.a((ChildJob) ZeusTransformUtils.preCheckCast(this, ChildJob.class, "com.byted.broadcast.lite"));
        a(a2);
        if (m()) {
            a2.a();
            a((ChildHandle) ZeusTransformUtils.preCheckCast(NonDisposableHandle.a, ChildHandle.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // kotlinx.coroutines.Job
    public boolean b() {
        Object l = l();
        return ZeusTransformUtils.instanceOf(l, Incomplete.class) && ((Incomplete) ZeusTransformUtils.preCheckCast(l, Incomplete.class, "com.byted.broadcast.lite")).getA();
    }

    public final boolean m() {
        return !ZeusTransformUtils.instanceOf(l(), Incomplete.class);
    }

    private final Object a(b bVar, Object obj) {
        boolean f2;
        Throwable a2;
        boolean z = true;
        if (ac.a()) {
            if (!(l() == bVar)) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new AssertionError(), Throwable.class, "com.byted.broadcast.lite"));
            }
        }
        if (ac.a() && !(!bVar.e())) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new AssertionError(), Throwable.class, "com.byted.broadcast.lite"));
        }
        if (ac.a() && !bVar.c()) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new AssertionError(), Throwable.class, "com.byted.broadcast.lite"));
        }
        CompletedExceptionally completedExceptionally = (CompletedExceptionally) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(obj, CompletedExceptionally.class) ? null : obj, CompletedExceptionally.class, "com.byted.broadcast.lite");
        Throwable th = completedExceptionally != null ? completedExceptionally.a : null;
        synchronized (bVar) {
            f2 = bVar.f();
            List<Throwable> b2 = bVar.b(th);
            a2 = a(bVar, (List<? extends Throwable>) b2);
            if (a2 != null) {
                a(a2, (List<? extends Throwable>) b2);
            }
        }
        if (a2 != null && a2 != th) {
            obj = new CompletedExceptionally(a2, false, 2, null);
        }
        if (a2 != null) {
            if (!e(a2) && !d(a2)) {
                z = false;
            }
            if (z) {
                if (obj == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
                }
                ((CompletedExceptionally) ZeusTransformUtils.preCheckCast(obj, CompletedExceptionally.class, "com.byted.broadcast.lite")).c();
            }
        }
        if (!f2) {
            c(a2);
        }
        b(obj);
        boolean compareAndSet = a.compareAndSet(this, bVar, be.a(obj));
        if (ac.a() && !compareAndSet) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new AssertionError(), Throwable.class, "com.byted.broadcast.lite"));
        }
        b((Incomplete) ZeusTransformUtils.preCheckCast(bVar, Incomplete.class, "com.byted.broadcast.lite"), obj);
        return obj;
    }

    private final Throwable a(b bVar, List<? extends Throwable> list) {
        Object obj;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Object obj2 = null;
        if (list2.isEmpty()) {
            if (!bVar.f()) {
                return null;
            }
            return (Throwable) ZeusTransformUtils.preCheckCast(new JobCancellationException(f(), (Throwable) ZeusTransformUtils.preCheckCast(null, Throwable.class, "com.byted.broadcast.lite"), (Job) ZeusTransformUtils.preCheckCast(this, Job.class, "com.byted.broadcast.lite")), Throwable.class, "com.byted.broadcast.lite");
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (!ZeusTransformUtils.instanceOf((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"), CancellationException.class)) {
                break;
            }
        }
        Throwable th = (Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite");
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) ZeusTransformUtils.preCheckCast(list2.get(0), Throwable.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(th2, TimeoutCancellationException.class)) {
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                Throwable th3 = (Throwable) ZeusTransformUtils.preCheckCast(next, Throwable.class, "com.byted.broadcast.lite");
                if (th3 != th2 && ZeusTransformUtils.instanceOf(th3, TimeoutCancellationException.class)) {
                    obj2 = next;
                    break;
                }
            }
            Throwable th4 = (Throwable) ZeusTransformUtils.preCheckCast(obj2, Throwable.class, "com.byted.broadcast.lite");
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    private final void a(Throwable th, List<? extends Throwable> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2.size() <= 1) {
            return;
        }
        Set newSetFromMap = Collections.newSetFromMap((Map) ZeusTransformUtils.preCheckCast(new IdentityHashMap(list2.size()), Map.class, "com.byted.broadcast.lite"));
        Throwable a2 = !ac.c() ? th : kotlinx.coroutines.internal.r.a(th);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Throwable th2 = (Throwable) ZeusTransformUtils.preCheckCast(it.next(), Throwable.class, "com.byted.broadcast.lite");
            if (ac.c()) {
                th2 = kotlinx.coroutines.internal.r.a(th2);
            }
            if (th2 != th && th2 != a2 && !ZeusTransformUtils.instanceOf(th2, CancellationException.class) && newSetFromMap.add(th2)) {
                kotlin.b.a(th, th2);
            }
        }
    }

    private final boolean a(Incomplete incomplete, Object obj) {
        Incomplete incomplete2 = (Incomplete) ZeusTransformUtils.wrapperContextForParams(incomplete, Incomplete.class, "com.byted.broadcast.lite");
        if (ac.a()) {
            if (!(ZeusTransformUtils.instanceOf(incomplete2, Empty.class) || ZeusTransformUtils.instanceOf(incomplete2, JobNode.class))) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new AssertionError(), Throwable.class, "com.byted.broadcast.lite"));
            }
        }
        if (ac.a() && !(!ZeusTransformUtils.instanceOf(obj, CompletedExceptionally.class))) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new AssertionError(), Throwable.class, "com.byted.broadcast.lite"));
        }
        if (!a.compareAndSet(this, incomplete2, be.a(obj))) {
            return false;
        }
        c((Throwable) null);
        b(obj);
        b(incomplete2, obj);
        return true;
    }

    private final void b(Incomplete incomplete, Object obj) {
        Incomplete incomplete2 = (Incomplete) ZeusTransformUtils.wrapperContextForParams(incomplete, Incomplete.class, "com.byted.broadcast.lite");
        ChildHandle k = k();
        if (k != null) {
            k.a();
            a((ChildHandle) ZeusTransformUtils.preCheckCast(NonDisposableHandle.a, ChildHandle.class, "com.byted.broadcast.lite"));
        }
        if (!ZeusTransformUtils.instanceOf(obj, CompletedExceptionally.class)) {
            obj = null;
        }
        CompletedExceptionally completedExceptionally = (CompletedExceptionally) ZeusTransformUtils.preCheckCast(obj, CompletedExceptionally.class, "com.byted.broadcast.lite");
        Throwable th = completedExceptionally != null ? completedExceptionally.a : null;
        if (ZeusTransformUtils.instanceOf(incomplete2, JobNode.class)) {
            try {
                ((JobNode) ZeusTransformUtils.preCheckCast(incomplete2, JobNode.class, "com.byted.broadcast.lite")).b(th);
                return;
            } catch (Throwable th2) {
                a((Throwable) ZeusTransformUtils.preCheckCast(new CompletionHandlerException("Exception in completion handler " + incomplete2 + " for " + this, th2), Throwable.class, "com.byted.broadcast.lite"));
                return;
            }
        }
        NodeList a2 = incomplete2.getA();
        if (a2 != null) {
            b(a2, th);
        }
    }

    private final void a(NodeList nodeList, Throwable th) {
        c(th);
        Throwable th2 = (Throwable) ZeusTransformUtils.preCheckCast(null, Throwable.class, "com.byted.broadcast.lite");
        Object e2 = ((LockFreeLinkedListHead) ZeusTransformUtils.preCheckCast(nodeList, LockFreeLinkedListHead.class, "com.byted.broadcast.lite")).e();
        if (e2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
        }
        for (LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) ZeusTransformUtils.preCheckCast(e2, LockFreeLinkedListNode.class, "com.byted.broadcast.lite"); !kotlin.jvm.internal.l.a(lockFreeLinkedListNode, r9); lockFreeLinkedListNode = lockFreeLinkedListNode.f()) {
            if (ZeusTransformUtils.instanceOf(lockFreeLinkedListNode, JobCancellingNode.class)) {
                JobNode jobNode = (JobNode) ZeusTransformUtils.preCheckCast(lockFreeLinkedListNode, JobNode.class, "com.byted.broadcast.lite");
                try {
                    jobNode.b(th);
                } catch (Throwable th3) {
                    if (th2 != null) {
                        kotlin.b.a(th2, th3);
                        if (th2 != null) {
                        }
                    }
                    th2 = (Throwable) ZeusTransformUtils.preCheckCast(new CompletionHandlerException("Exception in completion handler " + jobNode + " for " + ((JobSupport) ZeusTransformUtils.preCheckCast(this, JobSupport.class, "com.byted.broadcast.lite")), th3), Throwable.class, "com.byted.broadcast.lite");
                    kotlin.ab abVar = kotlin.ab.a;
                }
            }
        }
        if (th2 != null) {
            a(th2);
        }
        e(th);
    }

    private final boolean e(Throwable th) {
        if (p()) {
            return true;
        }
        boolean instanceOf = ZeusTransformUtils.instanceOf(th, CancellationException.class);
        ChildHandle k = k();
        return (k == null || k == NonDisposableHandle.a) ? instanceOf : k.a(th) || instanceOf;
    }

    private final int a(Object obj) {
        Empty empty;
        if (ZeusTransformUtils.instanceOf(obj, Empty.class)) {
            if (((Empty) ZeusTransformUtils.preCheckCast(obj, Empty.class, "com.byted.broadcast.lite")).getA()) {
                return 0;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            empty = be.f1741g;
            if (!atomicReferenceFieldUpdater.compareAndSet(this, obj, empty)) {
                return -1;
            }
            e();
            return 1;
        }
        if (!ZeusTransformUtils.instanceOf(obj, InactiveNodeList.class)) {
            return 0;
        }
        if (!a.compareAndSet(this, obj, ((InactiveNodeList) ZeusTransformUtils.preCheckCast(obj, InactiveNodeList.class, "com.byted.broadcast.lite")).getA())) {
            return -1;
        }
        e();
        return 1;
    }

    @Override // kotlinx.coroutines.Job
    public final CancellationException i() {
        Object l = l();
        if (ZeusTransformUtils.instanceOf(l, b.class)) {
            Throwable d2 = ((b) ZeusTransformUtils.preCheckCast(l, b.class, "com.byted.broadcast.lite")).d();
            if (d2 != null) {
                CancellationException a2 = a(d2, ad.b(this) + " is cancelling");
                if (a2 != null) {
                    return a2;
                }
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(("Job is still new or active: " + this).toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
        if (ZeusTransformUtils.instanceOf(l, Incomplete.class)) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(("Job is still new or active: " + this).toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
        if (ZeusTransformUtils.instanceOf(l, CompletedExceptionally.class)) {
            return a(this, ((CompletedExceptionally) ZeusTransformUtils.preCheckCast(l, CompletedExceptionally.class, "com.byted.broadcast.lite")).a, null, 1, null);
        }
        return (CancellationException) ZeusTransformUtils.preCheckCast(new JobCancellationException(ad.b(this) + " has completed normally", null, (Job) ZeusTransformUtils.preCheckCast(this, Job.class, "com.byted.broadcast.lite")), CancellationException.class, "com.byted.broadcast.lite");
    }

    public static /* synthetic */ CancellationException a(JobSupport jobSupport, Throwable th, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i & 1) != 0) {
            str = (String) ZeusTransformUtils.preCheckCast(null, String.class, "com.byted.broadcast.lite");
        }
        return jobSupport.a(th, str);
    }

    public final CancellationException a(Throwable th, String str) {
        CancellationException cancellationException = (CancellationException) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(th, CancellationException.class) ? null : th, CancellationException.class, "com.byted.broadcast.lite");
        if (cancellationException != null) {
            return cancellationException;
        }
        if (str == null) {
            str = f();
        }
        return (CancellationException) ZeusTransformUtils.preCheckCast(new JobCancellationException(str, th, (Job) ZeusTransformUtils.preCheckCast(this, Job.class, "com.byted.broadcast.lite")), CancellationException.class, "com.byted.broadcast.lite");
    }

    @Override // kotlinx.coroutines.Job
    public final DisposableHandle a(boolean z, boolean z2, Function1<? super Throwable, kotlin.ab> function1) {
        Function1<? super Throwable, kotlin.ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        JobNode<?> jobNode = (JobNode) ZeusTransformUtils.preCheckCast(null, JobNode.class, "com.byted.broadcast.lite");
        while (true) {
            Object l = l();
            if (ZeusTransformUtils.instanceOf(l, Empty.class)) {
                if (((Empty) ZeusTransformUtils.preCheckCast(l, Empty.class, "com.byted.broadcast.lite")).getA()) {
                    if (jobNode == null) {
                        jobNode = a(function12, z);
                    }
                    if (a.compareAndSet(this, l, jobNode)) {
                        return (DisposableHandle) ZeusTransformUtils.preCheckCast(jobNode, DisposableHandle.class, "com.byted.broadcast.lite");
                    }
                } else {
                    a((Empty) ZeusTransformUtils.preCheckCast(l, Empty.class, "com.byted.broadcast.lite"));
                }
            } else if (ZeusTransformUtils.instanceOf(l, Incomplete.class)) {
                NodeList a2 = ((Incomplete) ZeusTransformUtils.preCheckCast(l, Incomplete.class, "com.byted.broadcast.lite")).getA();
                if (a2 != null) {
                    Throwable th = (Throwable) ZeusTransformUtils.preCheckCast(null, Throwable.class, "com.byted.broadcast.lite");
                    DisposableHandle disposableHandle = (DisposableHandle) ZeusTransformUtils.preCheckCast(NonDisposableHandle.a, DisposableHandle.class, "com.byted.broadcast.lite");
                    if (z && ZeusTransformUtils.instanceOf(l, b.class)) {
                        synchronized (l) {
                            th = ((b) ZeusTransformUtils.preCheckCast(l, b.class, "com.byted.broadcast.lite")).d();
                            if (th == null || (ZeusTransformUtils.instanceOf(function12, ChildHandleNode.class) && !((b) ZeusTransformUtils.preCheckCast(l, b.class, "com.byted.broadcast.lite")).c())) {
                                if (jobNode == null) {
                                    jobNode = a(function12, z);
                                }
                                if (a(l, a2, jobNode)) {
                                    if (th == null) {
                                        return (DisposableHandle) ZeusTransformUtils.preCheckCast(jobNode, DisposableHandle.class, "com.byted.broadcast.lite");
                                    }
                                    disposableHandle = (DisposableHandle) ZeusTransformUtils.preCheckCast(jobNode, DisposableHandle.class, "com.byted.broadcast.lite");
                                }
                            }
                            kotlin.ab abVar = kotlin.ab.a;
                        }
                    }
                    if (th != null) {
                        if (z2) {
                            function12.invoke(th);
                        }
                        return disposableHandle;
                    }
                    if (jobNode == null) {
                        jobNode = a(function12, z);
                    }
                    if (a(l, a2, jobNode)) {
                        return (DisposableHandle) ZeusTransformUtils.preCheckCast(jobNode, DisposableHandle.class, "com.byted.broadcast.lite");
                    }
                } else {
                    if (l == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.JobNode<*>");
                    }
                    b((JobNode<?>) ZeusTransformUtils.preCheckCast(l, JobNode.class, "com.byted.broadcast.lite"));
                }
            } else {
                if (z2) {
                    if (!ZeusTransformUtils.instanceOf(l, CompletedExceptionally.class)) {
                        l = null;
                    }
                    CompletedExceptionally completedExceptionally = (CompletedExceptionally) ZeusTransformUtils.preCheckCast(l, CompletedExceptionally.class, "com.byted.broadcast.lite");
                    function12.invoke(completedExceptionally != null ? completedExceptionally.a : null);
                }
                return (DisposableHandle) ZeusTransformUtils.preCheckCast(NonDisposableHandle.a, DisposableHandle.class, "com.byted.broadcast.lite");
            }
        }
    }

    private final JobNode<?> a(Function1<? super Throwable, kotlin.ab> function1, boolean z) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        if (z) {
            JobCancellingNode jobCancellingNode = (JobCancellingNode) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(function12, JobCancellingNode.class) ? function12 : null, JobCancellingNode.class, "com.byted.broadcast.lite");
            if (jobCancellingNode != null) {
                if (ac.a()) {
                    if (!(jobCancellingNode.b == ((JobSupport) ZeusTransformUtils.preCheckCast(this, JobSupport.class, "com.byted.broadcast.lite")))) {
                        throw ((Throwable) ZeusTransformUtils.preCheckCast(new AssertionError(), Throwable.class, "com.byted.broadcast.lite"));
                    }
                }
                if (jobCancellingNode != null) {
                    return (JobNode) ZeusTransformUtils.preCheckCast(jobCancellingNode, JobNode.class, "com.byted.broadcast.lite");
                }
            }
            return (JobNode) ZeusTransformUtils.preCheckCast(new InvokeOnCancelling((Job) ZeusTransformUtils.preCheckCast(this, Job.class, "com.byted.broadcast.lite"), function12), JobNode.class, "com.byted.broadcast.lite");
        }
        JobNode<?> jobNode = (JobNode) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(function12, JobNode.class) ? function12 : null, JobNode.class, "com.byted.broadcast.lite");
        if (jobNode != null) {
            if (ac.a()) {
                if (!(jobNode.b == ((JobSupport) ZeusTransformUtils.preCheckCast(this, JobSupport.class, "com.byted.broadcast.lite")) && !ZeusTransformUtils.instanceOf(jobNode, JobCancellingNode.class))) {
                    throw ((Throwable) ZeusTransformUtils.preCheckCast(new AssertionError(), Throwable.class, "com.byted.broadcast.lite"));
                }
            }
            if (jobNode != null) {
                return jobNode;
            }
        }
        return (JobNode) ZeusTransformUtils.preCheckCast(new InvokeOnCompletion((Job) ZeusTransformUtils.preCheckCast(this, Job.class, "com.byted.broadcast.lite"), function12), JobNode.class, "com.byted.broadcast.lite");
    }

    private final boolean a(Object obj, NodeList nodeList, JobNode<?> jobNode) {
        int a2;
        LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) ZeusTransformUtils.preCheckCast(nodeList, LockFreeLinkedListNode.class, "com.byted.broadcast.lite");
        LockFreeLinkedListNode.a aVar = (LockFreeLinkedListNode.a) ZeusTransformUtils.preCheckCast(new c((LockFreeLinkedListNode) ZeusTransformUtils.preCheckCast(jobNode, LockFreeLinkedListNode.class, "com.byted.broadcast.lite"), (LockFreeLinkedListNode) ZeusTransformUtils.preCheckCast(jobNode, LockFreeLinkedListNode.class, "com.byted.broadcast.lite"), this, obj), LockFreeLinkedListNode.a.class, "com.byted.broadcast.lite");
        do {
            a2 = lockFreeLinkedListNode.g().a((LockFreeLinkedListNode) ZeusTransformUtils.preCheckCast(jobNode, LockFreeLinkedListNode.class, "com.byted.broadcast.lite"), lockFreeLinkedListNode, aVar);
            if (a2 == 1) {
                return true;
            }
        } while (a2 != 2);
        return false;
    }

    private final void a(Empty empty) {
        NodeList nodeList = new NodeList();
        a.compareAndSet(this, empty, (Incomplete) (empty.getA() ? ZeusTransformUtils.preCheckCast(nodeList, Incomplete.class, "com.byted.broadcast.lite") : ZeusTransformUtils.preCheckCast(new InactiveNodeList(nodeList), Incomplete.class, "com.byted.broadcast.lite")));
    }

    private final void b(JobNode<?> jobNode) {
        jobNode.a((LockFreeLinkedListNode) ZeusTransformUtils.preCheckCast(new NodeList(), LockFreeLinkedListNode.class, "com.byted.broadcast.lite"));
        a.compareAndSet(this, jobNode, jobNode.f());
    }

    @Override // kotlinx.coroutines.ChildJob
    public final void a(ParentJob parentJob) {
        e((ParentJob) ZeusTransformUtils.wrapperContextForParams(parentJob, ParentJob.class, "com.byted.broadcast.lite"));
    }

    public boolean b(Throwable th) {
        if (ZeusTransformUtils.instanceOf(th, CancellationException.class)) {
            return true;
        }
        return e((Object) th) && q();
    }

    public final boolean e(Object obj) {
        Object obj2;
        Symbol symbol;
        Symbol symbol2;
        Symbol symbol3;
        obj2 = be.b;
        if (n() && (obj2 = c(obj)) == be.a) {
            return true;
        }
        symbol = be.b;
        if (obj2 == symbol) {
            obj2 = h(obj);
        }
        symbol2 = be.b;
        if (obj2 == symbol2 || obj2 == be.a) {
            return true;
        }
        symbol3 = be.f1738d;
        if (obj2 == symbol3) {
            return false;
        }
        d(obj2);
        return true;
    }

    @Override // kotlinx.coroutines.ParentJob
    public CancellationException o() {
        Throwable th;
        Object l = l();
        if (ZeusTransformUtils.instanceOf(l, b.class)) {
            th = ((b) ZeusTransformUtils.preCheckCast(l, b.class, "com.byted.broadcast.lite")).d();
        } else if (ZeusTransformUtils.instanceOf(l, CompletedExceptionally.class)) {
            th = ((CompletedExceptionally) ZeusTransformUtils.preCheckCast(l, CompletedExceptionally.class, "com.byted.broadcast.lite")).a;
        } else {
            if (ZeusTransformUtils.instanceOf(l, Incomplete.class)) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(("Cannot be cancelling child in this state: " + l).toString()), Throwable.class, "com.byted.broadcast.lite"));
            }
            th = null;
        }
        CancellationException cancellationException = (CancellationException) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(th, CancellationException.class) ? th : null, CancellationException.class, "com.byted.broadcast.lite");
        if (cancellationException != null) {
            return cancellationException;
        }
        return (CancellationException) ZeusTransformUtils.preCheckCast(new JobCancellationException("Parent job is " + j(l), th, (Job) ZeusTransformUtils.preCheckCast(this, Job.class, "com.byted.broadcast.lite")), CancellationException.class, "com.byted.broadcast.lite");
    }

    private final Throwable g(Object obj) {
        if (!(obj != null ? ZeusTransformUtils.instanceOf(obj, Throwable.class) : true)) {
            if (obj != null) {
                return (Throwable) ZeusTransformUtils.preCheckCast(((ParentJob) ZeusTransformUtils.preCheckCast(obj, ParentJob.class, "com.byted.broadcast.lite")).o(), Throwable.class, "com.byted.broadcast.lite");
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        }
        if (obj != null) {
            return (Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite");
        }
        return (Throwable) ZeusTransformUtils.preCheckCast(new JobCancellationException(f(), (Throwable) ZeusTransformUtils.preCheckCast(null, Throwable.class, "com.byted.broadcast.lite"), (Job) ZeusTransformUtils.preCheckCast(this, Job.class, "com.byted.broadcast.lite")), Throwable.class, "com.byted.broadcast.lite");
    }

    private final Object h(Object obj) {
        Symbol symbol;
        Symbol symbol2;
        Symbol symbol3;
        Symbol symbol4;
        Symbol symbol5;
        Symbol symbol6;
        Throwable th = (Throwable) ZeusTransformUtils.preCheckCast(null, Throwable.class, "com.byted.broadcast.lite");
        while (true) {
            Object l = l();
            if (!ZeusTransformUtils.instanceOf(l, b.class)) {
                if (!ZeusTransformUtils.instanceOf(l, Incomplete.class)) {
                    symbol3 = be.f1738d;
                    return symbol3;
                }
                if (th == null) {
                    th = g(obj);
                }
                if (((Incomplete) ZeusTransformUtils.preCheckCast(l, Incomplete.class, "com.byted.broadcast.lite")).getA()) {
                    if (a((Incomplete) ZeusTransformUtils.preCheckCast(l, Incomplete.class, "com.byted.broadcast.lite"), th)) {
                        symbol4 = be.b;
                        return symbol4;
                    }
                } else {
                    Object a2 = a(l, new CompletedExceptionally(th, false, 2, null));
                    symbol5 = be.b;
                    if (a2 != symbol5) {
                        symbol6 = be.c;
                        if (a2 != symbol6) {
                            return a2;
                        }
                    } else {
                        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(("Cannot happen in " + l).toString()), Throwable.class, "com.byted.broadcast.lite"));
                    }
                }
            } else {
                synchronized (l) {
                    if (((b) ZeusTransformUtils.preCheckCast(l, b.class, "com.byted.broadcast.lite")).e()) {
                        symbol2 = be.f1738d;
                        return symbol2;
                    }
                    boolean f2 = ((b) ZeusTransformUtils.preCheckCast(l, b.class, "com.byted.broadcast.lite")).f();
                    if (obj != null || !f2) {
                        if (th == null) {
                            th = g(obj);
                        }
                        ((b) ZeusTransformUtils.preCheckCast(l, b.class, "com.byted.broadcast.lite")).c(th);
                    }
                    Throwable d2 = f2 ^ true ? ((b) ZeusTransformUtils.preCheckCast(l, b.class, "com.byted.broadcast.lite")).d() : null;
                    if (d2 != null) {
                        a(((b) ZeusTransformUtils.preCheckCast(l, b.class, "com.byted.broadcast.lite")).getA(), d2);
                    }
                    symbol = be.b;
                    return symbol;
                }
            }
        }
    }

    private final NodeList a(Incomplete incomplete) {
        Incomplete incomplete2 = (Incomplete) ZeusTransformUtils.wrapperContextForParams(incomplete, Incomplete.class, "com.byted.broadcast.lite");
        NodeList a2 = incomplete2.getA();
        if (a2 != null) {
            return a2;
        }
        if (ZeusTransformUtils.instanceOf(incomplete2, Empty.class)) {
            return new NodeList();
        }
        if (ZeusTransformUtils.instanceOf(incomplete2, JobNode.class)) {
            b((JobNode<?>) ZeusTransformUtils.preCheckCast(incomplete2, JobNode.class, "com.byted.broadcast.lite"));
            return null;
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(("State should have list: " + incomplete2).toString()), Throwable.class, "com.byted.broadcast.lite"));
    }

    private final boolean a(Incomplete incomplete, Throwable th) {
        Incomplete incomplete2 = (Incomplete) ZeusTransformUtils.wrapperContextForParams(incomplete, Incomplete.class, "com.byted.broadcast.lite");
        if (ac.a() && !(!ZeusTransformUtils.instanceOf(incomplete2, b.class))) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new AssertionError(), Throwable.class, "com.byted.broadcast.lite"));
        }
        if (ac.a() && !incomplete2.getA()) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new AssertionError(), Throwable.class, "com.byted.broadcast.lite"));
        }
        NodeList a2 = a(incomplete2);
        if (a2 == null) {
            return false;
        }
        if (!a.compareAndSet(this, incomplete2, new b(a2, false, th))) {
            return false;
        }
        a(a2, th);
        return true;
    }

    private final Object a(Object obj, Object obj2) {
        Symbol symbol;
        Symbol symbol2;
        if (!ZeusTransformUtils.instanceOf(obj, Incomplete.class)) {
            symbol2 = be.b;
            return symbol2;
        }
        if ((ZeusTransformUtils.instanceOf(obj, Empty.class) || ZeusTransformUtils.instanceOf(obj, JobNode.class)) && !ZeusTransformUtils.instanceOf(obj, ChildHandleNode.class) && !ZeusTransformUtils.instanceOf(obj2, CompletedExceptionally.class)) {
            if (a((Incomplete) ZeusTransformUtils.preCheckCast(obj, Incomplete.class, "com.byted.broadcast.lite"), obj2)) {
                return obj2;
            }
            symbol = be.c;
            return symbol;
        }
        return c((Incomplete) ZeusTransformUtils.preCheckCast(obj, Incomplete.class, "com.byted.broadcast.lite"), obj2);
    }

    private final Object c(Incomplete incomplete, Object obj) {
        Symbol symbol;
        Symbol symbol2;
        Symbol symbol3;
        Incomplete incomplete2 = (Incomplete) ZeusTransformUtils.wrapperContextForParams(incomplete, Incomplete.class, "com.byted.broadcast.lite");
        NodeList a2 = a(incomplete2);
        if (a2 == null) {
            symbol = be.c;
            return symbol;
        }
        b bVar = (b) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(incomplete2, b.class) ? null : incomplete2, b.class, "com.byted.broadcast.lite");
        if (bVar == null) {
            bVar = new b(a2, false, null);
        }
        synchronized (bVar) {
            if (bVar.c()) {
                symbol3 = be.b;
                return symbol3;
            }
            bVar.a(true);
            if (bVar != incomplete2 && !a.compareAndSet(this, incomplete2, bVar)) {
                symbol2 = be.c;
                return symbol2;
            }
            if (ac.a() && !(!bVar.e())) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new AssertionError(), Throwable.class, "com.byted.broadcast.lite"));
            }
            boolean f2 = bVar.f();
            CompletedExceptionally completedExceptionally = (CompletedExceptionally) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(obj, CompletedExceptionally.class) ? null : obj, CompletedExceptionally.class, "com.byted.broadcast.lite");
            if (completedExceptionally != null) {
                bVar.c(completedExceptionally.a);
            }
            Throwable d2 = true ^ f2 ? bVar.d() : null;
            kotlin.ab abVar = kotlin.ab.a;
            if (d2 != null) {
                a(a2, d2);
            }
            ChildHandleNode b2 = b(incomplete2);
            if (b2 != null && a(bVar, b2, obj)) {
                return be.a;
            }
            return a(bVar, obj);
        }
    }

    private final Throwable i(Object obj) {
        if (!ZeusTransformUtils.instanceOf(obj, CompletedExceptionally.class)) {
            obj = null;
        }
        CompletedExceptionally completedExceptionally = (CompletedExceptionally) ZeusTransformUtils.preCheckCast(obj, CompletedExceptionally.class, "com.byted.broadcast.lite");
        if (completedExceptionally != null) {
            return completedExceptionally.a;
        }
        return null;
    }

    private final ChildHandleNode b(Incomplete incomplete) {
        Incomplete incomplete2 = (Incomplete) ZeusTransformUtils.wrapperContextForParams(incomplete, Incomplete.class, "com.byted.broadcast.lite");
        ChildHandleNode childHandleNode = (ChildHandleNode) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(incomplete2, ChildHandleNode.class) ? null : incomplete2, ChildHandleNode.class, "com.byted.broadcast.lite");
        if (childHandleNode != null) {
            return childHandleNode;
        }
        NodeList a2 = incomplete2.getA();
        if (a2 != null) {
            return a((LockFreeLinkedListNode) ZeusTransformUtils.preCheckCast(a2, LockFreeLinkedListNode.class, "com.byted.broadcast.lite"));
        }
        return null;
    }

    private final boolean a(b bVar, ChildHandleNode childHandleNode, Object obj) {
        while (Job.a.a(childHandleNode.a, false, false, (Function1) ZeusTransformUtils.preCheckCast((CompletionHandlerBase) ZeusTransformUtils.preCheckCast(new a(this, bVar, childHandleNode, obj), CompletionHandlerBase.class, "com.byted.broadcast.lite"), Function1.class, "com.byted.broadcast.lite"), 1, null) == NonDisposableHandle.a) {
            childHandleNode = a((LockFreeLinkedListNode) ZeusTransformUtils.preCheckCast(childHandleNode, LockFreeLinkedListNode.class, "com.byted.broadcast.lite"));
            if (childHandleNode == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(b bVar, ChildHandleNode childHandleNode, Object obj) {
        if (ac.a()) {
            if (!(l() == bVar)) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new AssertionError(), Throwable.class, "com.byted.broadcast.lite"));
            }
        }
        ChildHandleNode a2 = a((LockFreeLinkedListNode) ZeusTransformUtils.preCheckCast(childHandleNode, LockFreeLinkedListNode.class, "com.byted.broadcast.lite"));
        if (a2 == null || !a(bVar, a2, obj)) {
            d(a(bVar, obj));
        }
    }

    private final ChildHandleNode a(LockFreeLinkedListNode lockFreeLinkedListNode) {
        while (lockFreeLinkedListNode.d()) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.g();
        }
        while (true) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.f();
            if (!lockFreeLinkedListNode.d()) {
                if (ZeusTransformUtils.instanceOf(lockFreeLinkedListNode, ChildHandleNode.class)) {
                    return (ChildHandleNode) ZeusTransformUtils.preCheckCast(lockFreeLinkedListNode, ChildHandleNode.class, "com.byted.broadcast.lite");
                }
                if (ZeusTransformUtils.instanceOf(lockFreeLinkedListNode, NodeList.class)) {
                    return null;
                }
            }
        }
    }

    @Override // kotlinx.coroutines.Job
    public final ChildHandle a(ChildJob childJob) {
        DisposableHandle a2 = Job.a.a(this, true, false, (Function1) ZeusTransformUtils.preCheckCast((CompletionHandlerBase) ZeusTransformUtils.preCheckCast(new ChildHandleNode(this, (ChildJob) ZeusTransformUtils.wrapperContextForParams(childJob, ChildJob.class, "com.byted.broadcast.lite")), CompletionHandlerBase.class, "com.byted.broadcast.lite"), Function1.class, "com.byted.broadcast.lite"), 2, null);
        if (a2 != null) {
            return (ChildHandle) ZeusTransformUtils.preCheckCast(a2, ChildHandle.class, "com.byted.broadcast.lite");
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.ChildHandle");
    }

    public void a(Throwable th) {
        throw th;
    }

    public String toString() {
        return r() + '@' + ad.a(this);
    }

    public final String r() {
        return g() + '{' + j(l()) + '}';
    }

    public String g() {
        return ad.b(this);
    }

    private final String j(Object obj) {
        return ZeusTransformUtils.instanceOf(obj, b.class) ? ((b) ZeusTransformUtils.preCheckCast(obj, b.class, "com.byted.broadcast.lite")).f() ? "Cancelling" : ((b) ZeusTransformUtils.preCheckCast(obj, b.class, "com.byted.broadcast.lite")).c() ? "Completing" : "Active" : ZeusTransformUtils.instanceOf(obj, Incomplete.class) ? ((Incomplete) ZeusTransformUtils.preCheckCast(obj, Incomplete.class, "com.byted.broadcast.lite")).getA() ? "Active" : "New" : ZeusTransformUtils.instanceOf(obj, CompletedExceptionally.class) ? "Cancelled" : "Completed";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: JobSupport.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\u0002\u0018\u00002\u00060\u0018j\u0002`,2\u00020-B!\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00050\rj\b\u0012\u0004\u0012\u00020\u0005`\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R(\u0010\u001e\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00188B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00038V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0013\u0010!\u001a\u00020\u00038F@\u0006¢\u0006\u0006\u001a\u0004\b!\u0010 R$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010 \"\u0004\b\"\u0010#R\u0013\u0010$\u001a\u00020\u00038F@\u0006¢\u0006\u0006\u001a\u0004\b$\u0010 R\u001c\u0010\u0002\u001a\u00020\u00018\u0016@\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0002\u0010%\u001a\u0004\b&\u0010'R(\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010\f¨\u0006+"}, d2 = {"Lkotlinx/coroutines/JobSupport$Finishing;", "Lkotlinx/coroutines/NodeList;", "list", "", "isCompleting", "", "rootCause", "<init>", "(Lkotlinx/coroutines/NodeList;ZLjava/lang/Throwable;)V", "exception", "", "addExceptionLocked", "(Ljava/lang/Throwable;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "allocateList", "()Ljava/util/ArrayList;", "proposedException", "", "sealLocked", "(Ljava/lang/Throwable;)Ljava/util/List;", "", "toString", "()Ljava/lang/String;", "", "value", "getExceptionsHolder", "()Ljava/lang/Object;", "setExceptionsHolder", "(Ljava/lang/Object;)V", "exceptionsHolder", "isActive", "()Z", "isCancelling", "setCompleting", "(Z)V", "isSealed", "Lkotlinx/coroutines/NodeList;", "getList", "()Lkotlinx/coroutines/NodeList;", "getRootCause", "()Ljava/lang/Throwable;", "setRootCause", "kotlinx-coroutines-core", "Lkotlinx/coroutines/internal/SynchronizedObject;", "Lkotlinx/coroutines/Incomplete;"}, k = 1, mv = {1, 1, 16})
    /* renamed from: kotlinx.coroutines.bd$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b implements Incomplete {
        private volatile Object _exceptionsHolder = null;
        private volatile int _isCompleting;
        private volatile Object _rootCause;
        private final NodeList a;

        @Override // kotlinx.coroutines.Incomplete
        /* renamed from: X_, reason: from getter */
        public NodeList getA() {
            return this.a;
        }

        public b(NodeList nodeList, boolean z, Throwable th) {
            this.a = nodeList;
            this._isCompleting = z ? 1 : 0;
            this._rootCause = th;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
        public final boolean c() {
            return this._isCompleting;
        }

        public final void a(boolean z) {
            this._isCompleting = z ? 1 : 0;
        }

        public final Throwable d() {
            return (Throwable) ZeusTransformUtils.preCheckCast(this._rootCause, Throwable.class, "com.byted.broadcast.lite");
        }

        public final void a(Throwable th) {
            this._rootCause = th;
        }

        /* renamed from: g, reason: from getter */
        private final Object get_exceptionsHolder() {
            return this._exceptionsHolder;
        }

        private final void a(Object obj) {
            this._exceptionsHolder = obj;
        }

        public final boolean e() {
            Symbol symbol;
            Object obj = get_exceptionsHolder();
            symbol = be.f1739e;
            return obj == symbol;
        }

        public final boolean f() {
            return d() != null;
        }

        @Override // kotlinx.coroutines.Incomplete
        /* renamed from: b */
        public boolean getA() {
            return d() == null;
        }

        public final List<Throwable> b(Throwable th) {
            ArrayList<Throwable> arrayList;
            Symbol symbol;
            Object obj = get_exceptionsHolder();
            if (obj == null) {
                arrayList = h();
            } else if (ZeusTransformUtils.instanceOf(obj, Throwable.class)) {
                ArrayList<Throwable> h = h();
                h.add(obj);
                arrayList = h;
            } else {
                if (!ZeusTransformUtils.instanceOf(obj, ArrayList.class)) {
                    throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(("State is " + obj).toString()), Throwable.class, "com.byted.broadcast.lite"));
                }
                arrayList = (ArrayList) ZeusTransformUtils.preCheckCast(obj, ArrayList.class, "com.byted.broadcast.lite");
            }
            Throwable d2 = d();
            if (d2 != null) {
                arrayList.add(0, d2);
            }
            if (th != null && (!kotlin.jvm.internal.l.a(th, d2))) {
                arrayList.add(th);
            }
            symbol = be.f1739e;
            a(symbol);
            return (List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite");
        }

        public final void c(Throwable th) {
            Throwable d2 = d();
            if (d2 == null) {
                a(th);
                return;
            }
            if (th == d2) {
                return;
            }
            Object obj = get_exceptionsHolder();
            if (obj == null) {
                a((Object) th);
                return;
            }
            if (ZeusTransformUtils.instanceOf(obj, Throwable.class)) {
                if (th == obj) {
                    return;
                }
                ArrayList<Throwable> h = h();
                h.add(obj);
                h.add(th);
                a(h);
                return;
            }
            if (ZeusTransformUtils.instanceOf(obj, ArrayList.class)) {
                ((ArrayList) ZeusTransformUtils.preCheckCast(obj, ArrayList.class, "com.byted.broadcast.lite")).add(th);
                return;
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(("State is " + obj).toString()), Throwable.class, "com.byted.broadcast.lite"));
        }

        private final ArrayList<Throwable> h() {
            return new ArrayList<>(4);
        }

        public String toString() {
            return "Finishing[cancelling=" + f() + ", completing=" + c() + ", rootCause=" + d() + ", exceptions=" + get_exceptionsHolder() + ", list=" + getA() + ']';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: JobSupport.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lkotlinx/coroutines/JobSupport$ChildCompletion;", "Lkotlinx/coroutines/JobNode;", "Lkotlinx/coroutines/Job;", "parent", "Lkotlinx/coroutines/JobSupport;", WsClientConstants.KEY_CONNECTION_STATE, "Lkotlinx/coroutines/JobSupport$Finishing;", "child", "Lkotlinx/coroutines/ChildHandleNode;", "proposedUpdate", "", "(Lkotlinx/coroutines/JobSupport;Lkotlinx/coroutines/JobSupport$Finishing;Lkotlinx/coroutines/ChildHandleNode;Ljava/lang/Object;)V", "invoke", "", "cause", "", "toString", "", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
    /* renamed from: kotlinx.coroutines.bd$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a extends JobNode<Job> {
        private final JobSupport a;

        /* renamed from: e, reason: collision with root package name */
        private final b f1735e;

        /* renamed from: f, reason: collision with root package name */
        private final ChildHandleNode f1736f;

        /* renamed from: g, reason: collision with root package name */
        private final Object f1737g;

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ kotlin.ab invoke(Throwable th) {
            b((Throwable) ZeusTransformUtils.preCheckCast(th, Throwable.class, "com.byted.broadcast.lite"));
            return kotlin.ab.a;
        }

        public a(JobSupport jobSupport, b bVar, ChildHandleNode childHandleNode, Object obj) {
            super((Job) ZeusTransformUtils.preCheckCast(childHandleNode.a, Job.class, "com.byted.broadcast.lite"));
            this.a = jobSupport;
            this.f1735e = bVar;
            this.f1736f = childHandleNode;
            this.f1737g = obj;
        }

        @Override // kotlinx.coroutines.CompletionHandlerBase
        public void b(Throwable th) {
            this.a.b(this.f1735e, this.f1736f, this.f1737g);
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        public String toString() {
            return "ChildCompletion[" + this.f1736f + ", " + this.f1737g + ']';
        }
    }

    public final Object l() {
        while (true) {
            Object obj = this._state;
            if (!ZeusTransformUtils.instanceOf(obj, OpDescriptor.class)) {
                return obj;
            }
            ((OpDescriptor) ZeusTransformUtils.preCheckCast(obj, OpDescriptor.class, "com.byted.broadcast.lite")).c(this);
        }
    }

    private final void b(NodeList nodeList, Throwable th) {
        Throwable th2 = (Throwable) ZeusTransformUtils.preCheckCast(null, Throwable.class, "com.byted.broadcast.lite");
        Object e2 = ((LockFreeLinkedListHead) ZeusTransformUtils.preCheckCast(nodeList, LockFreeLinkedListHead.class, "com.byted.broadcast.lite")).e();
        if (e2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
        }
        for (LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) ZeusTransformUtils.preCheckCast(e2, LockFreeLinkedListNode.class, "com.byted.broadcast.lite"); !kotlin.jvm.internal.l.a(lockFreeLinkedListNode, r9); lockFreeLinkedListNode = lockFreeLinkedListNode.f()) {
            if (ZeusTransformUtils.instanceOf(lockFreeLinkedListNode, JobNode.class)) {
                JobNode jobNode = (JobNode) ZeusTransformUtils.preCheckCast(lockFreeLinkedListNode, JobNode.class, "com.byted.broadcast.lite");
                try {
                    jobNode.b(th);
                } catch (Throwable th3) {
                    if (th2 != null) {
                        kotlin.b.a(th2, th3);
                        if (th2 != null) {
                        }
                    }
                    th2 = (Throwable) ZeusTransformUtils.preCheckCast(new CompletionHandlerException("Exception in completion handler " + jobNode + " for " + ((JobSupport) ZeusTransformUtils.preCheckCast(this, JobSupport.class, "com.byted.broadcast.lite")), th3), Throwable.class, "com.byted.broadcast.lite");
                    kotlin.ab abVar = kotlin.ab.a;
                }
            }
        }
        if (th2 != null) {
            a(th2);
        }
    }

    @Override // kotlinx.coroutines.Job
    public final boolean j() {
        int a2;
        do {
            a2 = a(l());
            if (a2 == 0) {
                return false;
            }
        } while (a2 != 1);
        return true;
    }

    public final void a(JobNode<?> jobNode) {
        Object l;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Empty empty;
        do {
            l = l();
            if (!ZeusTransformUtils.instanceOf(l, JobNode.class)) {
                if (!ZeusTransformUtils.instanceOf(l, Incomplete.class) || ((Incomplete) ZeusTransformUtils.preCheckCast(l, Incomplete.class, "com.byted.broadcast.lite")).getA() == null) {
                    return;
                }
                jobNode.c();
                return;
            }
            if (l != jobNode) {
                return;
            }
            atomicReferenceFieldUpdater = a;
            empty = be.f1741g;
        } while (!atomicReferenceFieldUpdater.compareAndSet(this, l, empty));
    }

    private final Object c(Object obj) {
        Symbol symbol;
        Object a2;
        Symbol symbol2;
        do {
            Object l = l();
            if (!ZeusTransformUtils.instanceOf(l, Incomplete.class) || (ZeusTransformUtils.instanceOf(l, b.class) && ((b) ZeusTransformUtils.preCheckCast(l, b.class, "com.byted.broadcast.lite")).c())) {
                symbol = be.b;
                return symbol;
            }
            a2 = a(l, new CompletedExceptionally(g(obj), false, 2, null));
            symbol2 = be.c;
        } while (a2 == symbol2);
        return a2;
    }

    public final Object f(Object obj) {
        Object a2;
        Symbol symbol;
        Symbol symbol2;
        do {
            a2 = a(l(), obj);
            symbol = be.b;
            if (a2 != symbol) {
                symbol2 = be.c;
            } else {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, i(obj)), Throwable.class, "com.byted.broadcast.lite"));
            }
        } while (a2 == symbol2);
        return a2;
    }
}
