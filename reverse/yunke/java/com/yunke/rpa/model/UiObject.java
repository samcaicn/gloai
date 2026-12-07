package com.yunke.rpa.model;
public class UiObject extends androidx.core.view.accessibility.AccessibilityNodeInfoCompat {
    public static final com.yunke.rpa.model.UiObject$Companion Companion;
    private final android.view.accessibility.AccessibilityNodeInfo ani;
    private final int depth;
    private int mDepth;
    private final int mIndexInParent;

    static UiObject()
    {
        com.yunke.rpa.model.UiObject.Companion = new com.yunke.rpa.model.UiObject$Companion(0);
        return;
    }

    public UiObject(android.view.accessibility.AccessibilityNodeInfo p4)
    {
        this(p4, 0, 2, 0);
        return;
    }

    public UiObject(android.view.accessibility.AccessibilityNodeInfo p2, int p3)
    {
        this(p2, 0, p3);
        return;
    }

    public UiObject(android.view.accessibility.AccessibilityNodeInfo p1, int p2, int p3)
    {
        super(p1);
        super.ani = p1;
        super.depth = p2;
        super.mIndexInParent = p3;
        super.mDepth = p2;
        return;
    }

    public synthetic UiObject(android.view.accessibility.AccessibilityNodeInfo p1, int p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = -1;
        }
        this(p1, p2);
        return;
    }

    public static final java.util.List findByIdInActiveWindow(String p1)
    {
        return com.yunke.rpa.model.UiObject.Companion.findByIdInActiveWindow(p1);
    }

    public static synthetic com.yunke.rpa.model.UiObject findByIdOne$default(com.yunke.rpa.model.UiObject p0, String p1, int p2, int p3, Object p4)
    {
        if (p4 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findByIdOne");
        } else {
            if ((p3 & 2) != 0) {
                p2 = 0;
            }
            return p0.findByIdOne(p1, p2);
        }
    }

    public static final com.yunke.rpa.model.UiObject findByIdOneInActiveWindow(String p1)
    {
        return com.yunke.rpa.model.UiObject.Companion.findByIdOneInActiveWindow(p1);
    }

    public static final com.yunke.rpa.model.UiObject findByIdOneInActiveWindow(String p1, int p2)
    {
        return com.yunke.rpa.model.UiObject.Companion.findByIdOneInActiveWindow(p1, p2);
    }

    public final boolean accessibilityFocused()
    {
        return this.isAccessibilityFocused();
    }

    public android.graphics.Rect bounds()
    {
        return com.yunke.rpa.util.b.a.a(this);
    }

    public final boolean checkable()
    {
        return this.isCheckable();
    }

    public final boolean checked()
    {
        return this.isChecked();
    }

    public final com.yunke.rpa.model.UiObject child(int p4)
    {
        try {
            android.view.accessibility.AccessibilityNodeInfo v1_0 = super.getChild(p4);
        } catch (IllegalStateException) {
            return 0;
        }
        if (v1_0 != null) {
            return new com.yunke.rpa.model.UiObject(v1_0.unwrap(), (this.mDepth + 1), p4);
        } else {
            return 0;
        }
    }

    public int childCount()
    {
        return this.getChildCount();
    }

    public final java.util.ArrayList children()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList(this.getChildCount());
        int v1_1 = this.getChildCount();
        int v2 = 0;
        while (v2 < v1_1) {
            v0_1.add(this.child(v2));
            v2++;
        }
        return v0_1;
    }

    public String className()
    {
        int v0_1 = this.getClassName();
        if (v0_1 == 0) {
            return 0;
        } else {
            return v0_1.toString();
        }
    }

    public boolean click()
    {
        return this.performAction(16);
    }

    public final boolean clickable()
    {
        return this.isClickable();
    }

    public void clicks()
    {
        try {
            if (!this.performAction(16)) {
                android.accessibilityservice.AccessibilityService v0_10 = new android.graphics.Rect();
                this.getBoundsInScreen(v0_10);
                android.accessibilityservice.GestureDescription v7_3 = new android.accessibilityservice.GestureDescription$Builder;
                v7_3();
                android.graphics.Path v2_0 = new android.graphics.Path();
                int v1_0 = v0_10.left;
                long v3_0 = 0;
                if (v1_0 < 0) {
                    v1_0 = 0;
                }
                int v4_3 = v0_10.top;
                if (v4_3 >= 0) {
                    v3_0 = v4_3;
                } else {
                }
                v2_0.moveTo((((float) v1_0) + (((float) v0_10.width()) / 1073741824)), (((float) v3_0) + (((float) v0_10.height()) / 1073741824)));
                v7_3.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v2_0, 0, 100));
                android.accessibilityservice.GestureDescription v7_1 = v7_3.build();
                android.accessibilityservice.AccessibilityService v0_7 = n3.d.c().b();
                if (v0_7 != null) {
                    android.accessibilityservice.AccessibilityService v0_8 = v0_7.c();
                    if (v0_8 != null) {
                        v0_8.dispatchGesture(v7_1, 0, 0);
                    }
                }
            }
        } catch (android.accessibilityservice.AccessibilityService v0_9) {
            v0_9.printStackTrace();
            return;
        }
        return;
    }

    public final int depth()
    {
        return this.mDepth;
    }

    public String desc()
    {
        int v0_1 = this.getContentDescription();
        if (v0_1 == 0) {
            return 0;
        } else {
            return v0_1.toString();
        }
    }

    public int drawingOrder()
    {
        return this.getDrawingOrder();
    }

    public final boolean enabled()
    {
        return this.isEnabled();
    }

    public final java.util.List find(com.yunke.rpa.util.BySelector p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "selector");
        return p2.q(this);
    }

    public java.util.List findAccessibilityNodeInfosByText(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        this = super.findAccessibilityNodeInfosByText(p2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(this, "findAccessibilityNodeInfosByText(...)");
        return this;
    }

    public final java.util.List findById(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "id");
        if (this.ani != null) {
            java.util.Iterator v6_2 = this.findAccessibilityNodeInfosByViewId(p6);
            if (v6_2 != null) {
                java.util.ArrayList v0_1 = new java.util.ArrayList(v6_2.size());
                java.util.Iterator v6_1 = v6_2.iterator();
                while (v6_1.hasNext()) {
                    android.view.accessibility.AccessibilityNodeInfo v1_3 = ((androidx.core.view.accessibility.AccessibilityNodeInfoCompat) v6_1.next()).unwrap();
                    if (v1_3 != null) {
                        v0_1.add(new com.yunke.rpa.model.UiObject(v1_3, this.mDepth, -1));
                    }
                }
                return v0_1;
            } else {
                return kotlin.collections.o.j();
            }
        } else {
            return kotlin.collections.o.j();
        }
    }

    public final com.yunke.rpa.model.UiObject findByIdOne(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "id");
        return com.yunke.rpa.model.UiObject.findByIdOne$default(this, p4, 0, 2, 0);
    }

    public final com.yunke.rpa.model.UiObject findByIdOne(String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        if (this.ani != null) {
            android.view.accessibility.AccessibilityNodeInfo v3_4 = this.findAccessibilityNodeInfosByViewId(p3);
            if (v3_4 != null) {
                if ((v3_4.isEmpty()) || ((p4 < null) || (p4 >= v3_4.size()))) {
                    return 0;
                } else {
                    android.view.accessibility.AccessibilityNodeInfo v3_3 = ((androidx.core.view.accessibility.AccessibilityNodeInfoCompat) v3_4.get(p4)).unwrap();
                    if (v3_3 != null) {
                        return new com.yunke.rpa.model.UiObject(v3_3, this.mDepth, -1);
                    } else {
                        return 0;
                    }
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final com.yunke.rpa.model.UiObject findOne(com.yunke.rpa.util.BySelector p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "selector");
        return p2.x(this);
    }

    public boolean focus()
    {
        return this.performAction(1);
    }

    public final boolean focusable()
    {
        return this.isFocusable();
    }

    public final boolean focused()
    {
        return this.isFocused();
    }

    public final android.view.accessibility.AccessibilityNodeInfo getAni()
    {
        return this.ani;
    }

    public final int getDepth()
    {
        return this.depth;
    }

    public final int getMIndexInParent()
    {
        return this.mIndexInParent;
    }

    public CharSequence getText()
    {
        if (!this.isPassword()) {
            return super.getText();
        } else {
            return "";
        }
    }

    public String id()
    {
        return this.getViewIdResourceName();
    }

    public final int indexInParent()
    {
        return this.mIndexInParent;
    }

    public boolean longClick()
    {
        return this.performAction(32);
    }

    public final boolean longClickable()
    {
        return this.isLongClickable();
    }

    public final String packageName()
    {
        int v0_1 = this.getPackageName();
        if (v0_1 == 0) {
            return 0;
        } else {
            return v0_1.toString();
        }
    }

    public com.yunke.rpa.model.UiObject parent()
    {
        try {
            android.view.accessibility.AccessibilityNodeInfo v1_0 = super.getParent();
        } catch (IllegalStateException) {
            return 0;
        }
        if (v1_0 != null) {
            return new com.yunke.rpa.model.UiObject(((android.view.accessibility.AccessibilityNodeInfo) v1_0.getInfo()), (this.mDepth - 1), -1);
        } else {
            return 0;
        }
    }

    public final boolean password()
    {
        return this.isPassword();
    }

    public boolean performAction(int p1)
    {
        try {
            return super.performAction(p1);
        } catch (IllegalStateException) {
            return 0;
        }
    }

    public boolean performAction(int p1, android.os.Bundle p2)
    {
        try {
            return super.performAction(p1, p2);
        } catch (IllegalStateException) {
            return 0;
        }
    }

    public void recycle()
    {
        try {
            super.recycle();
            return;
        } catch (Exception v2) {
            android.util.Log.e(" ", "-----UiObject=", this);
            return;
        }
    }

    public boolean scrollBackward()
    {
        return this.performAction(8192);
    }

    public boolean scrollForward()
    {
        return this.performAction(4096);
    }

    public final boolean scrollable()
    {
        return this.isScrollable();
    }

    public boolean select()
    {
        return this.performAction(4);
    }

    public final boolean selected()
    {
        return this.isSelected();
    }

    public boolean setText(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "text");
        android.os.Bundle v0_2 = new android.os.Bundle();
        v0_2.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", p3);
        return this.performAction(2097152, v0_2);
    }

    public String text()
    {
        String v0_1 = this.getText();
        if (v0_1 != null) {
            String v0_2 = v0_1.toString();
            if (v0_2 != null) {
                return v0_2;
            }
        }
        return "";
    }

    public final com.yunke.rpa.model.UiObjectByAuto toAuto()
    {
        return new com.yunke.rpa.model.UiObjectByAuto(this);
    }

    public final boolean visibleToUser()
    {
        return this.isVisibleToUser();
    }
}
