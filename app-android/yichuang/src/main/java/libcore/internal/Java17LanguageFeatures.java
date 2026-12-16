package libcore.internal;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public class Java17LanguageFeatures {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public static abstract class Shape {
    }

    public static String getTextBlock() {
        return "This is a\nmultiline\nstring.";
    }

    public static int calculateApproximateArea(Shape s) {
        if (s instanceof Triangle) {
            Triangle t = (Triangle) s;
            return (t.base * t.height) / 2;
        }
        if (s instanceof Rectangle) {
            Rectangle r = (Rectangle) s;
            return r.length * r.width;
        }
        if (s instanceof Circle) {
            Circle c = (Circle) s;
            return c.radius * c.radius * 3;
        }
        return 0;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public static class Triangle extends Shape {
        public final int base;
        public final int height;

        public Triangle(int base, int height) {
            this.base = base;
            this.height = height;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public static class Rectangle extends Shape {
        public final int length;
        public final int width;

        public Rectangle(int length, int width) {
            this.length = length;
            this.width = width;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public static class Circle extends Shape {
        public final int radius;

        public Circle(int radius) {
            this.radius = radius;
        }
    }

    public static Point buildPoint(int x, int y) {
        return new Point(x, y);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public static final class Point extends Record {
        private final int x;
        private final int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override // java.lang.Record
        public final boolean equals(Object o) {
            return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, Point.class, Object.class), Point.class, "x;y", "FIELD:Llibcore/internal/Java17LanguageFeatures$Point;->x:I", "FIELD:Llibcore/internal/Java17LanguageFeatures$Point;->y:I").dynamicInvoker().invoke(this, o) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, Point.class), Point.class, "x;y", "FIELD:Llibcore/internal/Java17LanguageFeatures$Point;->x:I", "FIELD:Llibcore/internal/Java17LanguageFeatures$Point;->y:I").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final String toString() {
            return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, Point.class), Point.class, "x;y", "FIELD:Llibcore/internal/Java17LanguageFeatures$Point;->x:I", "FIELD:Llibcore/internal/Java17LanguageFeatures$Point;->y:I").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        public int x() {
            return this.x;
        }

        public int y() {
            return this.y;
        }
    }

    public static int getSealedClassId(BaseSealedClass obj) {
        return obj.getId();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public static class BaseSealedClass {
        public int getId() {
            return 0;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public static final class FinalDerivedClass extends BaseSealedClass {
        @Override // libcore.internal.Java17LanguageFeatures.BaseSealedClass
        public int getId() {
            return 1;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public static class NonSealedDerivedClass extends BaseSealedClass {
        @Override // libcore.internal.Java17LanguageFeatures.BaseSealedClass
        public int getId() {
            return 2;
        }
    }
}
