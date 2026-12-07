package com.yunke.rpa.api;
public final class By$longClick$1 extends android.accessibilityservice.AccessibilityService$GestureResultCallback {
    final synthetic kotlin.jvm.internal.Ref$BooleanRef a;
    final synthetic android.os.Looper b;

    By$longClick$1(kotlin.jvm.internal.Ref$BooleanRef p1, android.os.Looper p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onCancelled(android.accessibilityservice.GestureDescription p3)
    {
        try {
            super.onCancelled(p3);
            this.a.element = 0;
            android.os.Looper v3_8 = this.b;
        } catch (android.os.Looper v3_5) {
            android.os.Looper v0_1 = new StringBuilder();
            v0_1.append("longClick onCancelled error: ");
            v0_1.append(v3_5);
            com.yunke.util.j.c("By", v0_1.toString());
            return;
        }
        if ((v3_8 == null) || ((!kotlin.jvm.internal.Intrinsics.areEqual(v3_8, android.os.Looper.myLooper())) || (!this.b.getThread().isAlive()))) {
            return;
        } else {
            this.b.quitSafely();
            return;
        }
    }

    public void onCompleted(android.accessibilityservice.GestureDescription p3)
    {
        try {
            super.onCompleted(p3);
            this.a.element = 1;
            android.os.Looper v3_8 = this.b;
        } catch (android.os.Looper v3_5) {
            android.os.Looper v0_1 = new StringBuilder();
            v0_1.append("longClick onCompleted error: ");
            v0_1.append(v3_5);
            com.yunke.util.j.c("By", v0_1.toString());
            return;
        }
        if ((v3_8 == null) || ((!kotlin.jvm.internal.Intrinsics.areEqual(v3_8, android.os.Looper.myLooper())) || (!this.b.getThread().isAlive()))) {
            return;
        } else {
            this.b.quitSafely();
            return;
        }
    }
}
