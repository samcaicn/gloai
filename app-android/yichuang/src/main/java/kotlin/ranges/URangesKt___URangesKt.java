package kotlin.ranges;

import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.ad;
import kotlin.jvm.internal.l;
import kotlin.random.Random;
import kotlin.random.e;
import kotlin.ranges.UIntProgression;
import kotlin.ranges.ULongProgression;

/* compiled from: _URanges.kt */
@Metadata(d1 = {"\u0000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0006\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001e\u0010\u0000\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001e\u0010\u0000\u001a\u00020\b*\u00020\b2\u0006\u0010\u0002\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001e\u0010\u0000\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001e\u0010\u000e\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0004\u001a\u001e\u0010\u000e\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0007\u001a\u001e\u0010\u000e\u001a\u00020\b*\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\n\u001a\u001e\u0010\u000e\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\r\u001a&\u0010\u0014\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a&\u0010\u0014\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a$\u0010\u0014\u001a\u00020\u0005*\u00020\u00052\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u001aH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a&\u0010\u0014\u001a\u00020\b*\u00020\b2\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a$\u0010\u0014\u001a\u00020\b*\u00020\b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u001aH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u001a&\u0010\u0014\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b!\u0010\"\u001a\u001f\u0010#\u001a\u00020$*\u00020%2\u0006\u0010&\u001a\u00020\u0001H\u0087\u0002ø\u0001\u0000¢\u0006\u0004\b'\u0010(\u001a\u001f\u0010#\u001a\u00020$*\u00020%2\b\u0010)\u001a\u0004\u0018\u00010\u0005H\u0087\nø\u0001\u0000¢\u0006\u0002\b*\u001a\u001f\u0010#\u001a\u00020$*\u00020%2\u0006\u0010&\u001a\u00020\bH\u0087\u0002ø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001a\u001f\u0010#\u001a\u00020$*\u00020%2\u0006\u0010&\u001a\u00020\u000bH\u0087\u0002ø\u0001\u0000¢\u0006\u0004\b-\u0010.\u001a\u001f\u0010#\u001a\u00020$*\u00020/2\u0006\u0010&\u001a\u00020\u0001H\u0087\u0002ø\u0001\u0000¢\u0006\u0004\b0\u00101\u001a\u001f\u0010#\u001a\u00020$*\u00020/2\u0006\u0010&\u001a\u00020\u0005H\u0087\u0002ø\u0001\u0000¢\u0006\u0004\b2\u00103\u001a\u001f\u0010#\u001a\u00020$*\u00020/2\b\u0010)\u001a\u0004\u0018\u00010\bH\u0087\nø\u0001\u0000¢\u0006\u0002\b4\u001a\u001f\u0010#\u001a\u00020$*\u00020/2\u0006\u0010&\u001a\u00020\u000bH\u0087\u0002ø\u0001\u0000¢\u0006\u0004\b5\u00106\u001a\u001f\u00107\u001a\u000208*\u00020\u00012\u0006\u00109\u001a\u00020\u0001H\u0087\u0004ø\u0001\u0000¢\u0006\u0004\b:\u0010;\u001a\u001f\u00107\u001a\u000208*\u00020\u00052\u0006\u00109\u001a\u00020\u0005H\u0087\u0004ø\u0001\u0000¢\u0006\u0004\b<\u0010=\u001a\u001f\u00107\u001a\u00020>*\u00020\b2\u0006\u00109\u001a\u00020\bH\u0087\u0004ø\u0001\u0000¢\u0006\u0004\b?\u0010@\u001a\u001f\u00107\u001a\u000208*\u00020\u000b2\u0006\u00109\u001a\u00020\u000bH\u0087\u0004ø\u0001\u0000¢\u0006\u0004\bA\u0010B\u001a\u0014\u0010C\u001a\u00020\u0005*\u000208H\u0007ø\u0001\u0000¢\u0006\u0002\u0010D\u001a\u0014\u0010C\u001a\u00020\b*\u00020>H\u0007ø\u0001\u0000¢\u0006\u0002\u0010E\u001a\u0011\u0010F\u001a\u0004\u0018\u00010\u0005*\u000208H\u0007ø\u0001\u0000\u001a\u0011\u0010F\u001a\u0004\u0018\u00010\b*\u00020>H\u0007ø\u0001\u0000\u001a\u0014\u0010G\u001a\u00020\u0005*\u000208H\u0007ø\u0001\u0000¢\u0006\u0002\u0010D\u001a\u0014\u0010G\u001a\u00020\b*\u00020>H\u0007ø\u0001\u0000¢\u0006\u0002\u0010E\u001a\u0011\u0010H\u001a\u0004\u0018\u00010\u0005*\u000208H\u0007ø\u0001\u0000\u001a\u0011\u0010H\u001a\u0004\u0018\u00010\b*\u00020>H\u0007ø\u0001\u0000\u001a\u0015\u0010I\u001a\u00020\u0005*\u00020%H\u0087\bø\u0001\u0000¢\u0006\u0002\u0010J\u001a\u001c\u0010I\u001a\u00020\u0005*\u00020%2\u0006\u0010I\u001a\u00020KH\u0007ø\u0001\u0000¢\u0006\u0002\u0010L\u001a\u0015\u0010I\u001a\u00020\b*\u00020/H\u0087\bø\u0001\u0000¢\u0006\u0002\u0010M\u001a\u001c\u0010I\u001a\u00020\b*\u00020/2\u0006\u0010I\u001a\u00020KH\u0007ø\u0001\u0000¢\u0006\u0002\u0010N\u001a\u0012\u0010O\u001a\u0004\u0018\u00010\u0005*\u00020%H\u0087\bø\u0001\u0000\u001a\u0019\u0010O\u001a\u0004\u0018\u00010\u0005*\u00020%2\u0006\u0010I\u001a\u00020KH\u0007ø\u0001\u0000\u001a\u0012\u0010O\u001a\u0004\u0018\u00010\b*\u00020/H\u0087\bø\u0001\u0000\u001a\u0019\u0010O\u001a\u0004\u0018\u00010\b*\u00020/2\u0006\u0010I\u001a\u00020KH\u0007ø\u0001\u0000\u001a\u001f\u0010P\u001a\u00020%*\u00020\u00012\u0006\u00109\u001a\u00020\u0001H\u0087\nø\u0001\u0000¢\u0006\u0004\bQ\u0010R\u001a\u001f\u0010P\u001a\u00020%*\u00020\u00052\u0006\u00109\u001a\u00020\u0005H\u0087\nø\u0001\u0000¢\u0006\u0004\bS\u0010T\u001a\u001f\u0010P\u001a\u00020/*\u00020\b2\u0006\u00109\u001a\u00020\bH\u0087\nø\u0001\u0000¢\u0006\u0004\bU\u0010V\u001a\u001f\u0010P\u001a\u00020%*\u00020\u000b2\u0006\u00109\u001a\u00020\u000bH\u0087\nø\u0001\u0000¢\u0006\u0004\bW\u0010X\u001a\f\u0010Y\u001a\u000208*\u000208H\u0007\u001a\f\u0010Y\u001a\u00020>*\u00020>H\u0007\u001a\u0015\u0010Z\u001a\u000208*\u0002082\u0006\u0010Z\u001a\u00020[H\u0087\u0004\u001a\u0015\u0010Z\u001a\u00020>*\u00020>2\u0006\u0010Z\u001a\u00020\\H\u0087\u0004\u001a\u001f\u0010]\u001a\u00020%*\u00020\u00012\u0006\u00109\u001a\u00020\u0001H\u0087\u0004ø\u0001\u0000¢\u0006\u0004\b^\u0010R\u001a\u001f\u0010]\u001a\u00020%*\u00020\u00052\u0006\u00109\u001a\u00020\u0005H\u0087\u0004ø\u0001\u0000¢\u0006\u0004\b_\u0010T\u001a\u001f\u0010]\u001a\u00020/*\u00020\b2\u0006\u00109\u001a\u00020\bH\u0087\u0004ø\u0001\u0000¢\u0006\u0004\b`\u0010V\u001a\u001f\u0010]\u001a\u00020%*\u00020\u000b2\u0006\u00109\u001a\u00020\u000bH\u0087\u0004ø\u0001\u0000¢\u0006\u0004\ba\u0010X\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006b"}, d2 = {"coerceAtLeast", "Lkotlin/UByte;", "minimumValue", "coerceAtLeast-Kr8caGY", "(BB)B", "Lkotlin/UInt;", "coerceAtLeast-J1ME1BU", "(II)I", "Lkotlin/ULong;", "coerceAtLeast-eb3DHEI", "(JJ)J", "Lkotlin/UShort;", "coerceAtLeast-5PvTz6A", "(SS)S", "coerceAtMost", "maximumValue", "coerceAtMost-Kr8caGY", "coerceAtMost-J1ME1BU", "coerceAtMost-eb3DHEI", "coerceAtMost-5PvTz6A", "coerceIn", "coerceIn-b33U2AM", "(BBB)B", "coerceIn-WZ9TVnA", "(III)I", "range", "Lkotlin/ranges/ClosedRange;", "coerceIn-wuiCnnA", "(ILkotlin/ranges/ClosedRange;)I", "coerceIn-sambcqE", "(JJJ)J", "coerceIn-JPwROB0", "(JLkotlin/ranges/ClosedRange;)J", "coerceIn-VKSA0NQ", "(SSS)S", "contains", "", "Lkotlin/ranges/UIntRange;", "value", "contains-68kG9v0", "(Lkotlin/ranges/UIntRange;B)Z", "element", "contains-biwQdVI", "contains-fz5IDCE", "(Lkotlin/ranges/UIntRange;J)Z", "contains-ZsK3CEQ", "(Lkotlin/ranges/UIntRange;S)Z", "Lkotlin/ranges/ULongRange;", "contains-ULb-yJY", "(Lkotlin/ranges/ULongRange;B)Z", "contains-Gab390E", "(Lkotlin/ranges/ULongRange;I)Z", "contains-GYNo2lE", "contains-uhHAxoY", "(Lkotlin/ranges/ULongRange;S)Z", "downTo", "Lkotlin/ranges/UIntProgression;", "to", "downTo-Kr8caGY", "(BB)Lkotlin/ranges/UIntProgression;", "downTo-J1ME1BU", "(II)Lkotlin/ranges/UIntProgression;", "Lkotlin/ranges/ULongProgression;", "downTo-eb3DHEI", "(JJ)Lkotlin/ranges/ULongProgression;", "downTo-5PvTz6A", "(SS)Lkotlin/ranges/UIntProgression;", "first", "(Lkotlin/ranges/UIntProgression;)I", "(Lkotlin/ranges/ULongProgression;)J", "firstOrNull", "last", "lastOrNull", "random", "(Lkotlin/ranges/UIntRange;)I", "Lkotlin/random/Random;", "(Lkotlin/ranges/UIntRange;Lkotlin/random/Random;)I", "(Lkotlin/ranges/ULongRange;)J", "(Lkotlin/ranges/ULongRange;Lkotlin/random/Random;)J", "randomOrNull", "rangeUntil", "rangeUntil-Kr8caGY", "(BB)Lkotlin/ranges/UIntRange;", "rangeUntil-J1ME1BU", "(II)Lkotlin/ranges/UIntRange;", "rangeUntil-eb3DHEI", "(JJ)Lkotlin/ranges/ULongRange;", "rangeUntil-5PvTz6A", "(SS)Lkotlin/ranges/UIntRange;", "reversed", "step", "", "", "until", "until-Kr8caGY", "until-J1ME1BU", "until-eb3DHEI", "until-5PvTz6A", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xi = MediaPlayer.MEDIA_PLAYER_DEFAULT_RENDER, xs = "kotlin/ranges/URangesKt")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class URangesKt___URangesKt {
    public static final int first(UIntProgression uIntProgression) {
        l.e(uIntProgression, "<this>");
        if (uIntProgression.isEmpty()) {
            throw new NoSuchElementException("Progression " + uIntProgression + " is empty.");
        }
        return uIntProgression.getFirst();
    }

    public static final long first(ULongProgression uLongProgression) {
        l.e(uLongProgression, "<this>");
        if (uLongProgression.isEmpty()) {
            throw new NoSuchElementException("Progression " + uLongProgression + " is empty.");
        }
        return uLongProgression.getFirst();
    }

    public static final UInt firstOrNull(UIntProgression uIntProgression) {
        l.e(uIntProgression, "<this>");
        if (uIntProgression.isEmpty()) {
            return null;
        }
        return UInt.d(uIntProgression.getFirst());
    }

    public static final ULong firstOrNull(ULongProgression uLongProgression) {
        l.e(uLongProgression, "<this>");
        if (uLongProgression.isEmpty()) {
            return null;
        }
        return ULong.d(uLongProgression.getFirst());
    }

    public static final int last(UIntProgression uIntProgression) {
        l.e(uIntProgression, "<this>");
        if (uIntProgression.isEmpty()) {
            throw new NoSuchElementException("Progression " + uIntProgression + " is empty.");
        }
        return uIntProgression.getLast();
    }

    public static final long last(ULongProgression uLongProgression) {
        l.e(uLongProgression, "<this>");
        if (uLongProgression.isEmpty()) {
            throw new NoSuchElementException("Progression " + uLongProgression + " is empty.");
        }
        return uLongProgression.getLast();
    }

    public static final UInt lastOrNull(UIntProgression uIntProgression) {
        l.e(uIntProgression, "<this>");
        if (uIntProgression.isEmpty()) {
            return null;
        }
        return UInt.d(uIntProgression.getLast());
    }

    public static final ULong lastOrNull(ULongProgression uLongProgression) {
        l.e(uLongProgression, "<this>");
        if (uLongProgression.isEmpty()) {
            return null;
        }
        return ULong.d(uLongProgression.getLast());
    }

    private static final int random(UIntRange uIntRange) {
        l.e(uIntRange, "<this>");
        return URangesKt.random(uIntRange, (Random) ZeusTransformUtils.preCheckCast(Random.a, Random.class, "com.byted.broadcast.lite"));
    }

    private static final long random(ULongRange uLongRange) {
        l.e(uLongRange, "<this>");
        return URangesKt.random(uLongRange, (Random) ZeusTransformUtils.preCheckCast(Random.a, Random.class, "com.byted.broadcast.lite"));
    }

    public static final int random(UIntRange uIntRange, Random random) {
        l.e(uIntRange, "<this>");
        l.e(random, "random");
        try {
            return e.a(random, uIntRange);
        } catch (IllegalArgumentException e2) {
            throw new NoSuchElementException(e2.getMessage());
        }
    }

    public static final long random(ULongRange uLongRange, Random random) {
        l.e(uLongRange, "<this>");
        l.e(random, "random");
        try {
            return e.a(random, uLongRange);
        } catch (IllegalArgumentException e2) {
            throw new NoSuchElementException(e2.getMessage());
        }
    }

    private static final UInt randomOrNull(UIntRange uIntRange) {
        l.e(uIntRange, "<this>");
        return URangesKt.randomOrNull(uIntRange, (Random) ZeusTransformUtils.preCheckCast(Random.a, Random.class, "com.byted.broadcast.lite"));
    }

    private static final ULong randomOrNull(ULongRange uLongRange) {
        l.e(uLongRange, "<this>");
        return URangesKt.randomOrNull(uLongRange, (Random) ZeusTransformUtils.preCheckCast(Random.a, Random.class, "com.byted.broadcast.lite"));
    }

    public static final UInt randomOrNull(UIntRange uIntRange, Random random) {
        l.e(uIntRange, "<this>");
        l.e(random, "random");
        if (uIntRange.isEmpty()) {
            return null;
        }
        return UInt.d(e.a(random, uIntRange));
    }

    public static final ULong randomOrNull(ULongRange uLongRange, Random random) {
        l.e(uLongRange, "<this>");
        l.e(random, "random");
        if (uLongRange.isEmpty()) {
            return null;
        }
        return ULong.d(e.a(random, uLongRange));
    }

    /* renamed from: contains-biwQdVI, reason: not valid java name */
    private static final boolean m74containsbiwQdVI(UIntRange contains, UInt uInt) {
        l.e(contains, "$this$contains");
        return uInt != null && contains.m42containsWZ4Q5Ns(uInt.getB());
    }

    /* renamed from: contains-GYNo2lE, reason: not valid java name */
    private static final boolean m70containsGYNo2lE(ULongRange contains, ULong uLong) {
        l.e(contains, "$this$contains");
        return uLong != null && contains.m51containsVKZWuLQ(uLong.getB());
    }

    /* renamed from: contains-68kG9v0, reason: not valid java name */
    public static final boolean m69contains68kG9v0(UIntRange contains, byte b) {
        l.e(contains, "$this$contains");
        return contains.m42containsWZ4Q5Ns(UInt.c(b & 255));
    }

    /* renamed from: contains-ULb-yJY, reason: not valid java name */
    public static final boolean m72containsULbyJY(ULongRange contains, byte b) {
        l.e(contains, "$this$contains");
        return contains.m51containsVKZWuLQ(ULong.c(b & 255));
    }

    /* renamed from: contains-Gab390E, reason: not valid java name */
    public static final boolean m71containsGab390E(ULongRange contains, int i) {
        l.e(contains, "$this$contains");
        return contains.m51containsVKZWuLQ(ULong.c(i & 4294967295L));
    }

    /* renamed from: contains-fz5IDCE, reason: not valid java name */
    public static final boolean m75containsfz5IDCE(UIntRange contains, long j) {
        l.e(contains, "$this$contains");
        return ULong.c(j >>> 32) == 0 && contains.m42containsWZ4Q5Ns(UInt.c((int) j));
    }

    /* renamed from: contains-ZsK3CEQ, reason: not valid java name */
    public static final boolean m73containsZsK3CEQ(UIntRange contains, short s) {
        l.e(contains, "$this$contains");
        return contains.m42containsWZ4Q5Ns(UInt.c(s & 65535));
    }

    /* renamed from: contains-uhHAxoY, reason: not valid java name */
    public static final boolean m76containsuhHAxoY(ULongRange contains, short s) {
        l.e(contains, "$this$contains");
        return contains.m51containsVKZWuLQ(ULong.c(s & 65535));
    }

    /* renamed from: downTo-Kr8caGY, reason: not valid java name */
    public static final UIntProgression m79downToKr8caGY(byte b, byte b2) {
        return UIntProgression.INSTANCE.m39fromClosedRangeNkh28Cs(UInt.c(b & 255), UInt.c(b2 & 255), -1);
    }

    /* renamed from: downTo-J1ME1BU, reason: not valid java name */
    public static final UIntProgression m78downToJ1ME1BU(int i, int i2) {
        return UIntProgression.INSTANCE.m39fromClosedRangeNkh28Cs(i, i2, -1);
    }

    /* renamed from: downTo-eb3DHEI, reason: not valid java name */
    public static final ULongProgression m80downToeb3DHEI(long j, long j2) {
        return ULongProgression.INSTANCE.m48fromClosedRange7ftBX0g(j, j2, -1L);
    }

    /* renamed from: downTo-5PvTz6A, reason: not valid java name */
    public static final UIntProgression m77downTo5PvTz6A(short s, short s2) {
        return UIntProgression.INSTANCE.m39fromClosedRangeNkh28Cs(UInt.c(s & 65535), UInt.c(s2 & 65535), -1);
    }

    /* renamed from: rangeUntil-Kr8caGY, reason: not valid java name */
    private static final UIntRange m83rangeUntilKr8caGY(byte b, byte b2) {
        return URangesKt.m87untilKr8caGY(b, b2);
    }

    /* renamed from: rangeUntil-J1ME1BU, reason: not valid java name */
    private static final UIntRange m82rangeUntilJ1ME1BU(int i, int i2) {
        return URangesKt.m86untilJ1ME1BU(i, i2);
    }

    /* renamed from: rangeUntil-eb3DHEI, reason: not valid java name */
    private static final ULongRange m84rangeUntileb3DHEI(long j, long j2) {
        return URangesKt.m88untileb3DHEI(j, j2);
    }

    /* renamed from: rangeUntil-5PvTz6A, reason: not valid java name */
    private static final UIntRange m81rangeUntil5PvTz6A(short s, short s2) {
        return URangesKt.m85until5PvTz6A(s, s2);
    }

    public static final UIntProgression reversed(UIntProgression uIntProgression) {
        l.e(uIntProgression, "<this>");
        return UIntProgression.INSTANCE.m39fromClosedRangeNkh28Cs(uIntProgression.getLast(), uIntProgression.getFirst(), -uIntProgression.getStep());
    }

    public static final ULongProgression reversed(ULongProgression uLongProgression) {
        l.e(uLongProgression, "<this>");
        return ULongProgression.INSTANCE.m48fromClosedRange7ftBX0g(uLongProgression.getLast(), uLongProgression.getFirst(), -uLongProgression.getStep());
    }

    public static final UIntProgression step(UIntProgression uIntProgression, int i) {
        l.e(uIntProgression, "<this>");
        RangesKt.checkStepIsPositive(i > 0, (Number) ZeusTransformUtils.preCheckCast(Integer.valueOf(i), Number.class, "com.byted.broadcast.lite"));
        UIntProgression.Companion companion = UIntProgression.INSTANCE;
        int first = uIntProgression.getFirst();
        int last = uIntProgression.getLast();
        if (uIntProgression.getStep() <= 0) {
            i = -i;
        }
        return companion.m39fromClosedRangeNkh28Cs(first, last, i);
    }

    public static final ULongProgression step(ULongProgression uLongProgression, long j) {
        l.e(uLongProgression, "<this>");
        RangesKt.checkStepIsPositive(j > 0, (Number) ZeusTransformUtils.preCheckCast(Long.valueOf(j), Number.class, "com.byted.broadcast.lite"));
        ULongProgression.Companion companion = ULongProgression.INSTANCE;
        long first = uLongProgression.getFirst();
        long last = uLongProgression.getLast();
        if (uLongProgression.getStep() <= 0) {
            j = -j;
        }
        return companion.m48fromClosedRange7ftBX0g(first, last, j);
    }

    /* renamed from: until-Kr8caGY, reason: not valid java name */
    public static final UIntRange m87untilKr8caGY(byte b, byte b2) {
        return l.a(b2 & 255, 0) <= 0 ? UIntRange.INSTANCE.getEMPTY() : new UIntRange(UInt.c(b & 255), UInt.c(UInt.c(r3) - 1), null);
    }

    /* renamed from: until-J1ME1BU, reason: not valid java name */
    public static final UIntRange m86untilJ1ME1BU(int i, int i2) {
        return ad.a(i2, 0) <= 0 ? UIntRange.INSTANCE.getEMPTY() : new UIntRange(i, UInt.c(i2 - 1), null);
    }

    /* renamed from: until-eb3DHEI, reason: not valid java name */
    public static final ULongRange m88untileb3DHEI(long j, long j2) {
        return ad.a(j2, 0L) <= 0 ? ULongRange.INSTANCE.getEMPTY() : new ULongRange(j, ULong.c(j2 - ULong.c(1 & 4294967295L)), null);
    }

    /* renamed from: until-5PvTz6A, reason: not valid java name */
    public static final UIntRange m85until5PvTz6A(short s, short s2) {
        return l.a(s2 & 65535, 0) <= 0 ? UIntRange.INSTANCE.getEMPTY() : new UIntRange(UInt.c(s & 65535), UInt.c(UInt.c(r3) - 1), null);
    }

    /* renamed from: coerceAtLeast-J1ME1BU, reason: not valid java name */
    public static final int m56coerceAtLeastJ1ME1BU(int i, int i2) {
        return ad.a(i, i2) < 0 ? i2 : i;
    }

    /* renamed from: coerceAtLeast-eb3DHEI, reason: not valid java name */
    public static final long m58coerceAtLeasteb3DHEI(long j, long j2) {
        return ad.a(j, j2) < 0 ? j2 : j;
    }

    /* renamed from: coerceAtLeast-Kr8caGY, reason: not valid java name */
    public static final byte m57coerceAtLeastKr8caGY(byte b, byte b2) {
        return l.a(b & 255, b2 & 255) < 0 ? b2 : b;
    }

    /* renamed from: coerceAtLeast-5PvTz6A, reason: not valid java name */
    public static final short m55coerceAtLeast5PvTz6A(short s, short s2) {
        return l.a(s & 65535, 65535 & s2) < 0 ? s2 : s;
    }

    /* renamed from: coerceAtMost-J1ME1BU, reason: not valid java name */
    public static final int m60coerceAtMostJ1ME1BU(int i, int i2) {
        return ad.a(i, i2) > 0 ? i2 : i;
    }

    /* renamed from: coerceAtMost-eb3DHEI, reason: not valid java name */
    public static final long m62coerceAtMosteb3DHEI(long j, long j2) {
        return ad.a(j, j2) > 0 ? j2 : j;
    }

    /* renamed from: coerceAtMost-Kr8caGY, reason: not valid java name */
    public static final byte m61coerceAtMostKr8caGY(byte b, byte b2) {
        return l.a(b & 255, b2 & 255) > 0 ? b2 : b;
    }

    /* renamed from: coerceAtMost-5PvTz6A, reason: not valid java name */
    public static final short m59coerceAtMost5PvTz6A(short s, short s2) {
        return l.a(s & 65535, 65535 & s2) > 0 ? s2 : s;
    }

    /* renamed from: coerceIn-WZ9TVnA, reason: not valid java name */
    public static final int m65coerceInWZ9TVnA(int i, int i2, int i3) {
        if (ad.a(i2, i3) <= 0) {
            return ad.a(i, i2) < 0 ? i2 : ad.a(i, i3) > 0 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((Object) UInt.a(i3)) + " is less than minimum " + ((Object) UInt.a(i2)) + '.');
    }

    /* renamed from: coerceIn-sambcqE, reason: not valid java name */
    public static final long m67coerceInsambcqE(long j, long j2, long j3) {
        if (ad.a(j2, j3) <= 0) {
            return ad.a(j, j2) < 0 ? j2 : ad.a(j, j3) > 0 ? j3 : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((Object) ULong.a(j3)) + " is less than minimum " + ((Object) ULong.a(j2)) + '.');
    }

    /* renamed from: coerceIn-b33U2AM, reason: not valid java name */
    public static final byte m66coerceInb33U2AM(byte b, byte b2, byte b3) {
        int i = b2 & 255;
        int i2 = b3 & 255;
        if (l.a(i, i2) <= 0) {
            int i3 = b & 255;
            return l.a(i3, i) < 0 ? b2 : l.a(i3, i2) > 0 ? b3 : b;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((Object) UByte.a(b3)) + " is less than minimum " + ((Object) UByte.a(b2)) + '.');
    }

    /* renamed from: coerceIn-VKSA0NQ, reason: not valid java name */
    public static final short m64coerceInVKSA0NQ(short s, short s2, short s3) {
        int i = s2 & 65535;
        int i2 = s3 & 65535;
        if (l.a(i, i2) <= 0) {
            int i3 = 65535 & s;
            return l.a(i3, i) < 0 ? s2 : l.a(i3, i2) > 0 ? s3 : s;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((Object) UShort.a(s3)) + " is less than minimum " + ((Object) UShort.a(s2)) + '.');
    }

    /* renamed from: coerceIn-wuiCnnA, reason: not valid java name */
    public static final int m68coerceInwuiCnnA(int i, ClosedRange<UInt> closedRange) {
        ClosedRange range = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(range, "range");
        if (ZeusTransformUtils.instanceOf(range, ClosedFloatingPointRange.class)) {
            return ((UInt) ZeusTransformUtils.preCheckCast(RangesKt.coerceIn(UInt.d(i), (ClosedFloatingPointRange<UInt>) ZeusTransformUtils.preCheckCast(range, ClosedFloatingPointRange.class, "com.byted.broadcast.lite")), UInt.class, "com.byted.broadcast.lite")).getB();
        }
        if (!range.isEmpty()) {
            return ad.a(i, ((UInt) ZeusTransformUtils.preCheckCast(range.getStart(), UInt.class, "com.byted.broadcast.lite")).getB()) < 0 ? ((UInt) ZeusTransformUtils.preCheckCast(range.getStart(), UInt.class, "com.byted.broadcast.lite")).getB() : ad.a(i, ((UInt) ZeusTransformUtils.preCheckCast(range.getEndInclusive(), UInt.class, "com.byted.broadcast.lite")).getB()) > 0 ? ((UInt) ZeusTransformUtils.preCheckCast(range.getEndInclusive(), UInt.class, "com.byted.broadcast.lite")).getB() : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }

    /* renamed from: coerceIn-JPwROB0, reason: not valid java name */
    public static final long m63coerceInJPwROB0(long j, ClosedRange<ULong> closedRange) {
        ClosedRange range = (ClosedRange) ZeusTransformUtils.wrapperContextForParams(closedRange, ClosedRange.class, "com.byted.broadcast.lite");
        l.e(range, "range");
        if (ZeusTransformUtils.instanceOf(range, ClosedFloatingPointRange.class)) {
            return ((ULong) ZeusTransformUtils.preCheckCast(RangesKt.coerceIn(ULong.d(j), (ClosedFloatingPointRange<ULong>) ZeusTransformUtils.preCheckCast(range, ClosedFloatingPointRange.class, "com.byted.broadcast.lite")), ULong.class, "com.byted.broadcast.lite")).getB();
        }
        if (!range.isEmpty()) {
            return ad.a(j, ((ULong) ZeusTransformUtils.preCheckCast(range.getStart(), ULong.class, "com.byted.broadcast.lite")).getB()) < 0 ? ((ULong) ZeusTransformUtils.preCheckCast(range.getStart(), ULong.class, "com.byted.broadcast.lite")).getB() : ad.a(j, ((ULong) ZeusTransformUtils.preCheckCast(range.getEndInclusive(), ULong.class, "com.byted.broadcast.lite")).getB()) > 0 ? ((ULong) ZeusTransformUtils.preCheckCast(range.getEndInclusive(), ULong.class, "com.byted.broadcast.lite")).getB() : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }
}
