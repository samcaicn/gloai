package com.yunke.rpa.filter;
public final class BooleanFilter$Companion {

    private BooleanFilter$Companion()
    {
        return;
    }

    public synthetic BooleanFilter$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.rpa.filter.BooleanFilter get(com.yunke.rpa.filter.BooleanFilter$a p6, boolean p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "supplier");
        com.yunke.rpa.filter.BooleanFilter[] v5_2 = ((com.yunke.rpa.filter.BooleanFilter[]) com.yunke.rpa.filter.BooleanFilter.h().get(p6));
        if (v5_2 == null) {
            com.yunke.rpa.filter.BooleanFilter[] v0 = new com.yunke.rpa.filter.BooleanFilter[2];
            int v2 = 0;
            while (v2 < 2) {
                int v4;
                if (v2 == 0) {
                    v4 = 0;
                } else {
                    v4 = 1;
                }
                v0[v2] = new com.yunke.rpa.filter.BooleanFilter(p6, v4);
                v2++;
            }
            com.yunke.rpa.filter.BooleanFilter.h().put(p6, v0);
            v5_2 = v0;
        }
        return v5_2[p7];
    }

    public final com.yunke.rpa.filter.BooleanFilter$a getACCESSIBILITY_FOCUSED()
    {
        return com.yunke.rpa.filter.BooleanFilter.b();
    }

    public final com.yunke.rpa.filter.BooleanFilter$a getCHECKABLE()
    {
        return com.yunke.rpa.filter.BooleanFilter.c();
    }

    public final com.yunke.rpa.filter.BooleanFilter$a getCHECKED()
    {
        return com.yunke.rpa.filter.BooleanFilter.d();
    }

    public final com.yunke.rpa.filter.BooleanFilter$a getCLICKABLE()
    {
        return com.yunke.rpa.filter.BooleanFilter.e();
    }

    public final com.yunke.rpa.filter.BooleanFilter$a getCONTENT_INVALID()
    {
        return com.yunke.rpa.filter.BooleanFilter.f();
    }

    public final com.yunke.rpa.filter.BooleanFilter$a getCONTEXT_CLICKABLE()
    {
        return com.yunke.rpa.filter.BooleanFilter.g();
    }

    public final com.yunke.rpa.filter.BooleanFilter$a getDISMISSABLE()
    {
        return com.yunke.rpa.filter.BooleanFilter.i();
    }

    public final com.yunke.rpa.filter.BooleanFilter$a getEDITABLE()
    {
        return com.yunke.rpa.filter.BooleanFilter.j();
    }

    public final com.yunke.rpa.filter.BooleanFilter$a getENABLED()
    {
        return com.yunke.rpa.filter.BooleanFilter.k();
    }

    public final com.yunke.rpa.filter.BooleanFilter$a getFOCUSABLE()
    {
        return com.yunke.rpa.filter.BooleanFilter.l();
    }

    public final com.yunke.rpa.filter.BooleanFilter$a getFOCUSED()
    {
        return com.yunke.rpa.filter.BooleanFilter.m();
    }

    public final com.yunke.rpa.filter.BooleanFilter$a getLONG_CLICKABLE()
    {
        return com.yunke.rpa.filter.BooleanFilter.n();
    }

    public final com.yunke.rpa.filter.BooleanFilter$a getMULTI_LINE()
    {
        return com.yunke.rpa.filter.BooleanFilter.o();
    }

    public final com.yunke.rpa.filter.BooleanFilter$a getPASSWORD()
    {
        return com.yunke.rpa.filter.BooleanFilter.p();
    }

    public final com.yunke.rpa.filter.BooleanFilter$a getSCROLLABLE()
    {
        return com.yunke.rpa.filter.BooleanFilter.q();
    }

    public final com.yunke.rpa.filter.BooleanFilter$a getSELECTED()
    {
        return com.yunke.rpa.filter.BooleanFilter.r();
    }

    public final com.yunke.rpa.filter.BooleanFilter$a getVISIBLE_TO_USER()
    {
        return com.yunke.rpa.filter.BooleanFilter.s();
    }
}
