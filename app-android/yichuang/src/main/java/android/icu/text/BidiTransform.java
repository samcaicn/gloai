package android.icu.text;

import android.icu.lang.UCharacter;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class BidiTransform {
    private Bidi bidi;
    private int reorderingOptions;
    private int shapingOptions;
    private String text;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum Mirroring {
        OFF,
        ON
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum Order {
        LOGICAL,
        VISUAL
    }

    public String transform(CharSequence text, byte inParaLevel, Order inOrder, byte outParaLevel, Order outOrder, Mirroring doMirroring, int shapingOptions) {
        if (text == null || inOrder == null || outOrder == null || doMirroring == null) {
            throw new IllegalArgumentException();
        }
        this.text = text.toString();
        byte[] levels = {inParaLevel, outParaLevel};
        resolveBaseDirection(levels);
        ReorderingScheme currentScheme = findMatchingScheme(levels[0], inOrder, levels[1], outOrder);
        if (currentScheme != null) {
            this.bidi = new Bidi();
            this.reorderingOptions = Mirroring.ON.equals(doMirroring) ? 2 : 0;
            this.shapingOptions = shapingOptions & (-5);
            currentScheme.doTransform(this);
        }
        return this.text;
    }

    private void resolveBaseDirection(byte[] levels) {
        byte b;
        if (!Bidi.IsDefaultLevel(levels[0])) {
            levels[0] = (byte) (levels[0] & 1);
        } else {
            byte level = Bidi.getBaseDirection(this.text);
            if (level != 3) {
                b = level;
            } else {
                b = levels[0] == Byte.MAX_VALUE ? (byte) 1 : (byte) 0;
            }
            levels[0] = b;
        }
        if (Bidi.IsDefaultLevel(levels[1])) {
            levels[1] = levels[0];
        } else {
            levels[1] = (byte) (levels[1] & 1);
        }
    }

    private ReorderingScheme findMatchingScheme(byte inLevel, Order inOrder, byte outLevel, Order outOrder) {
        for (ReorderingScheme scheme : ReorderingScheme.values()) {
            if (scheme.matches(inLevel, inOrder, outLevel, outOrder)) {
                return scheme;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resolve(byte level, int options) {
        this.bidi.setInverse((options & 5) != 0);
        this.bidi.setReorderingMode(options);
        this.bidi.setPara(this.text, level, (byte[]) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reorder() {
        this.text = this.bidi.writeReordered(this.reorderingOptions);
        this.reorderingOptions = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reverse() {
        this.text = Bidi.writeReverse(this.text, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mirror() {
        if ((this.reorderingOptions & 2) == 0) {
            return;
        }
        StringBuffer sb = new StringBuffer(this.text);
        byte[] levels = this.bidi.getLevels();
        int i = 0;
        int n = levels.length;
        while (i < n) {
            int ch = UTF16.charAt(sb, i);
            if ((levels[i] & 1) != 0) {
                UTF16.setCharAt(sb, i, UCharacter.getMirror(ch));
            }
            i += UTF16.getCharCount(ch);
        }
        this.text = sb.toString();
        this.reorderingOptions &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void shapeArabic(int digitsDir, int lettersDir) {
        if (digitsDir == lettersDir) {
            shapeArabic(this.shapingOptions | digitsDir);
        } else {
            shapeArabic((this.shapingOptions & (-25)) | digitsDir);
            shapeArabic((this.shapingOptions & (-225)) | lettersDir);
        }
    }

    private void shapeArabic(int options) {
        if (options != 0) {
            ArabicShaping shaper = new ArabicShaping(options);
            try {
                this.text = shaper.shape(this.text);
            } catch (ArabicShapingException e) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static abstract class ReorderingScheme {
        public static final ReorderingScheme LOG_LTR_TO_VIS_LTR = new AnonymousClass1("LOG_LTR_TO_VIS_LTR", 0);
        public static final ReorderingScheme LOG_RTL_TO_VIS_LTR = new AnonymousClass2("LOG_RTL_TO_VIS_LTR", 1);
        public static final ReorderingScheme LOG_LTR_TO_VIS_RTL = new AnonymousClass3("LOG_LTR_TO_VIS_RTL", 2);
        public static final ReorderingScheme LOG_RTL_TO_VIS_RTL = new AnonymousClass4("LOG_RTL_TO_VIS_RTL", 3);
        public static final ReorderingScheme VIS_LTR_TO_LOG_RTL = new AnonymousClass5("VIS_LTR_TO_LOG_RTL", 4);
        public static final ReorderingScheme VIS_RTL_TO_LOG_RTL = new AnonymousClass6("VIS_RTL_TO_LOG_RTL", 5);
        public static final ReorderingScheme VIS_LTR_TO_LOG_LTR = new AnonymousClass7("VIS_LTR_TO_LOG_LTR", 6);
        public static final ReorderingScheme VIS_RTL_TO_LOG_LTR = new AnonymousClass8("VIS_RTL_TO_LOG_LTR", 7);
        public static final ReorderingScheme LOG_LTR_TO_LOG_RTL = new AnonymousClass9("LOG_LTR_TO_LOG_RTL", 8);
        public static final ReorderingScheme LOG_RTL_TO_LOG_LTR = new AnonymousClass10("LOG_RTL_TO_LOG_LTR", 9);
        public static final ReorderingScheme VIS_LTR_TO_VIS_RTL = new AnonymousClass11("VIS_LTR_TO_VIS_RTL", 10);
        public static final ReorderingScheme VIS_RTL_TO_VIS_LTR = new AnonymousClass12("VIS_RTL_TO_VIS_LTR", 11);
        public static final ReorderingScheme LOG_LTR_TO_LOG_LTR = new AnonymousClass13("LOG_LTR_TO_LOG_LTR", 12);
        public static final ReorderingScheme LOG_RTL_TO_LOG_RTL = new AnonymousClass14("LOG_RTL_TO_LOG_RTL", 13);
        public static final ReorderingScheme VIS_LTR_TO_VIS_LTR = new AnonymousClass15("VIS_LTR_TO_VIS_LTR", 14);
        public static final ReorderingScheme VIS_RTL_TO_VIS_RTL = new AnonymousClass16("VIS_RTL_TO_VIS_RTL", 15);
        private static final /* synthetic */ ReorderingScheme[] $VALUES = $values();

        abstract void doTransform(BidiTransform bidiTransform);

        abstract boolean matches(byte b, Order order, byte b2, Order order2);

        /* renamed from: android.icu.text.BidiTransform$ReorderingScheme$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
        enum AnonymousClass1 extends ReorderingScheme {
            private AnonymousClass1(String str, int i) {
                super(str, i);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            boolean matches(byte inLevel, Order inOrder, byte outLevel, Order outOrder) {
                return BidiTransform.IsLTR(inLevel) && BidiTransform.IsLogical(inOrder) && BidiTransform.IsLTR(outLevel) && BidiTransform.IsVisual(outOrder);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            void doTransform(BidiTransform transform) {
                transform.shapeArabic(0, 0);
                transform.resolve((byte) 0, 0);
                transform.reorder();
            }
        }

        private static /* synthetic */ ReorderingScheme[] $values() {
            return new ReorderingScheme[]{LOG_LTR_TO_VIS_LTR, LOG_RTL_TO_VIS_LTR, LOG_LTR_TO_VIS_RTL, LOG_RTL_TO_VIS_RTL, VIS_LTR_TO_LOG_RTL, VIS_RTL_TO_LOG_RTL, VIS_LTR_TO_LOG_LTR, VIS_RTL_TO_LOG_LTR, LOG_LTR_TO_LOG_RTL, LOG_RTL_TO_LOG_LTR, VIS_LTR_TO_VIS_RTL, VIS_RTL_TO_VIS_LTR, LOG_LTR_TO_LOG_LTR, LOG_RTL_TO_LOG_RTL, VIS_LTR_TO_VIS_LTR, VIS_RTL_TO_VIS_RTL};
        }

        private ReorderingScheme(String str, int i) {
        }

        public static ReorderingScheme valueOf(String name) {
            return (ReorderingScheme) Enum.valueOf(ReorderingScheme.class, name);
        }

        public static ReorderingScheme[] values() {
            return (ReorderingScheme[]) $VALUES.clone();
        }

        /* renamed from: android.icu.text.BidiTransform$ReorderingScheme$2, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
        enum AnonymousClass2 extends ReorderingScheme {
            private AnonymousClass2(String str, int i) {
                super(str, i);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            boolean matches(byte inLevel, Order inOrder, byte outLevel, Order outOrder) {
                return BidiTransform.IsRTL(inLevel) && BidiTransform.IsLogical(inOrder) && BidiTransform.IsLTR(outLevel) && BidiTransform.IsVisual(outOrder);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            void doTransform(BidiTransform transform) {
                transform.resolve((byte) 1, 0);
                transform.reorder();
                transform.shapeArabic(0, 4);
            }
        }

        /* renamed from: android.icu.text.BidiTransform$ReorderingScheme$3, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
        enum AnonymousClass3 extends ReorderingScheme {
            private AnonymousClass3(String str, int i) {
                super(str, i);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            boolean matches(byte inLevel, Order inOrder, byte outLevel, Order outOrder) {
                return BidiTransform.IsLTR(inLevel) && BidiTransform.IsLogical(inOrder) && BidiTransform.IsRTL(outLevel) && BidiTransform.IsVisual(outOrder);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            void doTransform(BidiTransform transform) {
                transform.shapeArabic(0, 0);
                transform.resolve((byte) 0, 0);
                transform.reorder();
                transform.reverse();
            }
        }

        /* renamed from: android.icu.text.BidiTransform$ReorderingScheme$4, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
        enum AnonymousClass4 extends ReorderingScheme {
            private AnonymousClass4(String str, int i) {
                super(str, i);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            boolean matches(byte inLevel, Order inOrder, byte outLevel, Order outOrder) {
                return BidiTransform.IsRTL(inLevel) && BidiTransform.IsLogical(inOrder) && BidiTransform.IsRTL(outLevel) && BidiTransform.IsVisual(outOrder);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            void doTransform(BidiTransform transform) {
                transform.resolve((byte) 1, 0);
                transform.reorder();
                transform.shapeArabic(0, 4);
                transform.reverse();
            }
        }

        /* renamed from: android.icu.text.BidiTransform$ReorderingScheme$5, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
        enum AnonymousClass5 extends ReorderingScheme {
            private AnonymousClass5(String str, int i) {
                super(str, i);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            boolean matches(byte inLevel, Order inOrder, byte outLevel, Order outOrder) {
                return BidiTransform.IsLTR(inLevel) && BidiTransform.IsVisual(inOrder) && BidiTransform.IsRTL(outLevel) && BidiTransform.IsLogical(outOrder);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            void doTransform(BidiTransform transform) {
                transform.shapeArabic(0, 4);
                transform.resolve((byte) 1, 5);
                transform.reorder();
            }
        }

        /* renamed from: android.icu.text.BidiTransform$ReorderingScheme$6, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
        enum AnonymousClass6 extends ReorderingScheme {
            private AnonymousClass6(String str, int i) {
                super(str, i);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            boolean matches(byte inLevel, Order inOrder, byte outLevel, Order outOrder) {
                return BidiTransform.IsRTL(inLevel) && BidiTransform.IsVisual(inOrder) && BidiTransform.IsRTL(outLevel) && BidiTransform.IsLogical(outOrder);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            void doTransform(BidiTransform transform) {
                transform.reverse();
                transform.shapeArabic(0, 4);
                transform.resolve((byte) 1, 5);
                transform.reorder();
            }
        }

        /* renamed from: android.icu.text.BidiTransform$ReorderingScheme$7, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
        enum AnonymousClass7 extends ReorderingScheme {
            private AnonymousClass7(String str, int i) {
                super(str, i);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            boolean matches(byte inLevel, Order inOrder, byte outLevel, Order outOrder) {
                return BidiTransform.IsLTR(inLevel) && BidiTransform.IsVisual(inOrder) && BidiTransform.IsLTR(outLevel) && BidiTransform.IsLogical(outOrder);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            void doTransform(BidiTransform transform) {
                transform.resolve((byte) 0, 5);
                transform.reorder();
                transform.shapeArabic(0, 0);
            }
        }

        /* renamed from: android.icu.text.BidiTransform$ReorderingScheme$8, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
        enum AnonymousClass8 extends ReorderingScheme {
            private AnonymousClass8(String str, int i) {
                super(str, i);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            boolean matches(byte inLevel, Order inOrder, byte outLevel, Order outOrder) {
                return BidiTransform.IsRTL(inLevel) && BidiTransform.IsVisual(inOrder) && BidiTransform.IsLTR(outLevel) && BidiTransform.IsLogical(outOrder);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            void doTransform(BidiTransform transform) {
                transform.reverse();
                transform.resolve((byte) 0, 5);
                transform.reorder();
                transform.shapeArabic(0, 0);
            }
        }

        /* renamed from: android.icu.text.BidiTransform$ReorderingScheme$9, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
        enum AnonymousClass9 extends ReorderingScheme {
            private AnonymousClass9(String str, int i) {
                super(str, i);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            boolean matches(byte inLevel, Order inOrder, byte outLevel, Order outOrder) {
                return BidiTransform.IsLTR(inLevel) && BidiTransform.IsLogical(inOrder) && BidiTransform.IsRTL(outLevel) && BidiTransform.IsLogical(outOrder);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            void doTransform(BidiTransform transform) {
                transform.shapeArabic(0, 0);
                transform.resolve((byte) 0, 0);
                transform.mirror();
                transform.resolve((byte) 0, 3);
                transform.reorder();
            }
        }

        /* renamed from: android.icu.text.BidiTransform$ReorderingScheme$10, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
        enum AnonymousClass10 extends ReorderingScheme {
            private AnonymousClass10(String str, int i) {
                super(str, i);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            boolean matches(byte inLevel, Order inOrder, byte outLevel, Order outOrder) {
                return BidiTransform.IsRTL(inLevel) && BidiTransform.IsLogical(inOrder) && BidiTransform.IsLTR(outLevel) && BidiTransform.IsLogical(outOrder);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            void doTransform(BidiTransform transform) {
                transform.resolve((byte) 1, 0);
                transform.mirror();
                transform.resolve((byte) 1, 3);
                transform.reorder();
                transform.shapeArabic(0, 0);
            }
        }

        /* renamed from: android.icu.text.BidiTransform$ReorderingScheme$11, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
        enum AnonymousClass11 extends ReorderingScheme {
            private AnonymousClass11(String str, int i) {
                super(str, i);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            boolean matches(byte inLevel, Order inOrder, byte outLevel, Order outOrder) {
                return BidiTransform.IsLTR(inLevel) && BidiTransform.IsVisual(inOrder) && BidiTransform.IsRTL(outLevel) && BidiTransform.IsVisual(outOrder);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            void doTransform(BidiTransform transform) {
                transform.resolve((byte) 0, 0);
                transform.mirror();
                transform.shapeArabic(0, 4);
                transform.reverse();
            }
        }

        /* renamed from: android.icu.text.BidiTransform$ReorderingScheme$12, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
        enum AnonymousClass12 extends ReorderingScheme {
            private AnonymousClass12(String str, int i) {
                super(str, i);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            boolean matches(byte inLevel, Order inOrder, byte outLevel, Order outOrder) {
                return BidiTransform.IsRTL(inLevel) && BidiTransform.IsVisual(inOrder) && BidiTransform.IsLTR(outLevel) && BidiTransform.IsVisual(outOrder);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            void doTransform(BidiTransform transform) {
                transform.reverse();
                transform.resolve((byte) 0, 0);
                transform.mirror();
                transform.shapeArabic(0, 4);
            }
        }

        /* renamed from: android.icu.text.BidiTransform$ReorderingScheme$13, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
        enum AnonymousClass13 extends ReorderingScheme {
            private AnonymousClass13(String str, int i) {
                super(str, i);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            boolean matches(byte inLevel, Order inOrder, byte outLevel, Order outOrder) {
                return BidiTransform.IsLTR(inLevel) && BidiTransform.IsLogical(inOrder) && BidiTransform.IsLTR(outLevel) && BidiTransform.IsLogical(outOrder);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            void doTransform(BidiTransform transform) {
                transform.resolve((byte) 0, 0);
                transform.mirror();
                transform.shapeArabic(0, 0);
            }
        }

        /* renamed from: android.icu.text.BidiTransform$ReorderingScheme$14, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
        enum AnonymousClass14 extends ReorderingScheme {
            private AnonymousClass14(String str, int i) {
                super(str, i);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            boolean matches(byte inLevel, Order inOrder, byte outLevel, Order outOrder) {
                return BidiTransform.IsRTL(inLevel) && BidiTransform.IsLogical(inOrder) && BidiTransform.IsRTL(outLevel) && BidiTransform.IsLogical(outOrder);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            void doTransform(BidiTransform transform) {
                transform.resolve((byte) 1, 0);
                transform.mirror();
                transform.shapeArabic(4, 0);
            }
        }

        /* renamed from: android.icu.text.BidiTransform$ReorderingScheme$15, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
        enum AnonymousClass15 extends ReorderingScheme {
            private AnonymousClass15(String str, int i) {
                super(str, i);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            boolean matches(byte inLevel, Order inOrder, byte outLevel, Order outOrder) {
                return BidiTransform.IsLTR(inLevel) && BidiTransform.IsVisual(inOrder) && BidiTransform.IsLTR(outLevel) && BidiTransform.IsVisual(outOrder);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            void doTransform(BidiTransform transform) {
                transform.resolve((byte) 0, 0);
                transform.mirror();
                transform.shapeArabic(0, 4);
            }
        }

        /* renamed from: android.icu.text.BidiTransform$ReorderingScheme$16, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
        enum AnonymousClass16 extends ReorderingScheme {
            private AnonymousClass16(String str, int i) {
                super(str, i);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            boolean matches(byte inLevel, Order inOrder, byte outLevel, Order outOrder) {
                return BidiTransform.IsRTL(inLevel) && BidiTransform.IsVisual(inOrder) && BidiTransform.IsRTL(outLevel) && BidiTransform.IsVisual(outOrder);
            }

            @Override // android.icu.text.BidiTransform.ReorderingScheme
            void doTransform(BidiTransform transform) {
                transform.reverse();
                transform.resolve((byte) 0, 0);
                transform.mirror();
                transform.shapeArabic(0, 4);
                transform.reverse();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean IsLTR(byte level) {
        return (level & 1) == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean IsRTL(byte level) {
        return (level & 1) == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean IsLogical(Order order) {
        return Order.LOGICAL.equals(order);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean IsVisual(Order order) {
        return Order.VISUAL.equals(order);
    }
}
