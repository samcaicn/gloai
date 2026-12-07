package com.yunke.rpa.model;
public final class UiObjectByAuto extends com.yunke.rpa.model.UiObject {
    private final com.yunke.rpa.model.UiObject uiObject;

    public UiObjectByAuto(com.yunke.rpa.model.UiObject p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "uiObject");
        super(p4.getAni(), p4.depth(), p4.getMIndexInParent());
        super.uiObject = p4;
        return;
    }

    private final Boolean performMotoAction(int p8)
    {
        if ((p8 == 1) || ((p8 == 4) || (p8 == 16))) {
            Boolean v7_15 = this.uiObject.bounds();
            return Boolean.valueOf(com.yunke.rpa.util.c.a.o(v7_15.centerX(), v7_15.centerY()));
        } else {
            if (p8 == 32) {
                Boolean v7_5 = this.uiObject.bounds();
                return Boolean.valueOf(com.yunke.rpa.util.c.m(com.yunke.rpa.util.c.a, ((float) v7_5.centerX()), ((float) v7_5.centerY()), 0, 4, 0));
            } else {
                if (p8 == 4096) {
                    return Boolean.valueOf(this.performMotoScroll(1));
                } else {
                    if (p8 == 8192) {
                        return Boolean.valueOf(this.performMotoScroll(0));
                    } else {
                        return 0;
                    }
                }
            }
        }
    }

    private final boolean performMotoScroll(boolean p10)
    {
        boolean v9_4 = this.uiObject.bounds();
        if (!v9_4.isEmpty()) {
            int v3 = v9_4.centerX();
            int v0_0 = kotlin.ranges.a.d(v9_4.top, 0);
            boolean v9_3 = kotlin.ranges.a.d(v9_4.bottom, v0_0);
            com.yunke.rpa.util.c v2_0 = (v9_3 - v0_0);
            if (v2_0 > null) {
                com.yunke.rpa.util.c v2_3;
                int v1_3 = kotlin.ranges.a.d(((int) (((float) v2_0) * 1045220557)), 1);
                if (!p10) {
                    v2_3 = (v0_0 + v1_3);
                } else {
                    v2_3 = (v9_3 - v1_3);
                }
                int v0_1;
                if (!p10) {
                    v0_1 = (v9_3 - v1_3);
                } else {
                    v0_1 = (v0_0 + v1_3);
                }
                return com.yunke.rpa.util.c.a.n(v3, v2_3, v3, v0_1, 300);
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public boolean click()
    {
        if (!com.yunke.rpa.util.By.a.r()) {
            return super.click();
        } else {
            boolean v2_5 = this.uiObject.bounds();
            return com.yunke.rpa.util.c.a.o(v2_5.centerX(), v2_5.centerY());
        }
    }

    public void clicks()
    {
        if (!com.yunke.rpa.util.By.a.r()) {
            super.clicks();
            return;
        } else {
            int v2_3 = this.uiObject.bounds();
            com.yunke.rpa.util.c.a.o(v2_3.centerX(), v2_3.centerY());
            return;
        }
    }

    public boolean performAction(int p2)
    {
        if (com.yunke.rpa.util.By.a.r()) {
            Boolean v0_2 = this.performMotoAction(p2);
            if (v0_2 != null) {
                return v0_2.booleanValue();
            }
        }
        return super.performAction(p2);
    }

    public boolean performAction(int p2, android.os.Bundle p3)
    {
        if (com.yunke.rpa.util.By.a.r()) {
            Boolean v0_2 = this.performMotoAction(p2);
            if (v0_2 != null) {
                return v0_2.booleanValue();
            }
        }
        return super.performAction(p2, p3);
    }

    public boolean scrollBackward()
    {
        if (!com.yunke.rpa.util.By.a.r()) {
            return super.scrollBackward();
        } else {
            return this.performMotoScroll(1);
        }
    }

    public boolean scrollForward()
    {
        if (!com.yunke.rpa.util.By.a.r()) {
            return super.scrollForward();
        } else {
            return this.performMotoScroll(1);
        }
    }

    public boolean select()
    {
        if (!com.yunke.rpa.util.By.a.r()) {
            return super.select();
        } else {
            boolean v2_5 = this.uiObject.bounds();
            return com.yunke.rpa.util.c.a.o(v2_5.centerX(), v2_5.centerY());
        }
    }

    public boolean setText(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        if (!com.yunke.rpa.util.By.a.r()) {
            return super.setText(p2);
        } else {
            return com.yunke.rpa.util.c.a.i(this.uiObject.getAni(), p2);
        }
    }
}
