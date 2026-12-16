package com.mob.commons.cc;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class aa {
    private a a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class a {
        private Number a;
        private Number b;
        private Number c;
        private Number d;
        private boolean e;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r13v22, types: [java.lang.Number] */
        /* JADX WARN: Type inference failed for: r13v29 */
        /* JADX WARN: Type inference failed for: r13v30 */
        /* JADX WARN: Type inference failed for: r13v31 */
        /* JADX WARN: Type inference failed for: r13v32 */
        /* JADX WARN: Type inference failed for: r13v33 */
        /* JADX WARN: Type inference failed for: r13v34 */
        /* JADX WARN: Type inference failed for: r13v35 */
        /* JADX WARN: Type inference failed for: r13v36 */
        public a(Number number, Number number2, Number number3) {
            Number[] numberArr = {number, number2, number3};
            int[] iArr = {0, 0, 0};
            for (int i = 0; i < 3; i++) {
                Number number4 = numberArr[i];
                if (number4 != null) {
                    if (number4 instanceof Byte) {
                        iArr[i] = 1;
                    } else if (number4 instanceof Short) {
                        iArr[i] = 2;
                    } else if (number4 instanceof Integer) {
                        iArr[i] = 3;
                    } else if (number4 instanceof Long) {
                        iArr[i] = 4;
                    } else if (number4 instanceof Float) {
                        iArr[i] = 5;
                    } else if (number4 instanceof Double) {
                        iArr[i] = 6;
                    }
                }
            }
            int i2 = 0;
            for (int i3 = 0; i3 < 3; i3++) {
                if (i2 < iArr[i3]) {
                    i2 = iArr[i3];
                }
            }
            ?? r13 = number;
            if (number == null) {
                r13 = new Number[]{Integer.MIN_VALUE, Byte.MIN_VALUE, Short.MIN_VALUE, Integer.MIN_VALUE, Long.MIN_VALUE, Float.valueOf(Float.MIN_VALUE), Double.valueOf(Double.MIN_VALUE)}[i2];
            } else {
                switch (i2) {
                    case 1:
                        r13 = Byte.valueOf(Double.valueOf(String.valueOf(number)).byteValue());
                        break;
                    case 2:
                        r13 = Short.valueOf(Double.valueOf(String.valueOf(number)).shortValue());
                        break;
                    case 3:
                        r13 = Integer.valueOf(Double.valueOf(String.valueOf(number)).intValue());
                        break;
                    case 4:
                        r13 = Long.valueOf(Double.valueOf(String.valueOf(number)).longValue());
                        break;
                    case 5:
                        r13 = Float.valueOf(Double.valueOf(String.valueOf(number)).floatValue());
                        break;
                    case 6:
                        r13 = Double.valueOf(String.valueOf(number));
                        break;
                }
            }
            if (number2 == null) {
                number2 = new Number[]{Integer.MAX_VALUE, Byte.MAX_VALUE, Short.MAX_VALUE, Integer.MAX_VALUE, Long.MAX_VALUE, Float.valueOf(Float.MAX_VALUE), Double.valueOf(Double.MAX_VALUE)}[i2];
            } else {
                switch (i2) {
                    case 1:
                        number2 = Byte.valueOf(Double.valueOf(String.valueOf(number2)).byteValue());
                        break;
                    case 2:
                        number2 = Short.valueOf(Double.valueOf(String.valueOf(number2)).shortValue());
                        break;
                    case 3:
                        number2 = Integer.valueOf(Double.valueOf(String.valueOf(number2)).intValue());
                        break;
                    case 4:
                        number2 = Long.valueOf(Double.valueOf(String.valueOf(number2)).longValue());
                        break;
                    case 5:
                        number2 = Float.valueOf(Double.valueOf(String.valueOf(number2)).floatValue());
                        break;
                    case 6:
                        number2 = Double.valueOf(String.valueOf(number2));
                        break;
                }
            }
            this.a = r13;
            this.b = number2;
            this.c = number3;
            boolean z = ((Comparable) r13).compareTo(number2) > 0;
            this.e = z;
            if (this.c == null) {
                this.c = Integer.valueOf(z ? -1 : 1);
            }
        }

        public boolean a() {
            Object obj = this.d;
            if (obj == null) {
                obj = this.a;
            }
            return this.e ? ((Comparable) obj).compareTo(this.b) >= 0 : ((Comparable) obj).compareTo(this.b) <= 0;
        }

        public Number b() {
            if (this.d == null) {
                this.d = this.a;
            }
            Number number = this.d;
            Number number2 = this.c;
            if (number2 instanceof Double) {
                this.d = Double.valueOf(number.doubleValue() + this.c.doubleValue());
            } else if (number2 instanceof Float) {
                this.d = Float.valueOf(number.floatValue() + this.c.floatValue());
            } else if (number2 instanceof Long) {
                this.d = Long.valueOf(number.longValue() + this.c.longValue());
            } else if (number2 instanceof Integer) {
                this.d = Integer.valueOf(number.intValue() + this.c.intValue());
            } else if (number2 instanceof Short) {
                this.d = Integer.valueOf(number.shortValue() + this.c.shortValue());
            } else {
                this.d = Integer.valueOf(number.byteValue() + this.c.byteValue());
            }
            return number;
        }
    }

    public aa(Number number, Number number2, Number number3) {
        this.a = new a(number, number2, number3);
    }

    public a a() {
        return this.a;
    }

    public boolean b(Number number) {
        return a(number);
    }

    public boolean a(Number number) {
        return ((Comparable) this.a.a).compareTo(number) <= 0 && ((Comparable) this.a.b).compareTo(number) >= 0;
    }

    public Number[] b() {
        return new Number[]{this.a.a, this.a.b};
    }
}
