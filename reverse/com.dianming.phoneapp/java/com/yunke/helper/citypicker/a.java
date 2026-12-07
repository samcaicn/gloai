package com.yunke.helper.citypicker;
public class a {
    private static final String i = "CityPicker";
    private ref.WeakReference a;
    private ref.WeakReference b;
    private ref.WeakReference c;
    private boolean d;
    private int e;
    private y2.d f;
    private java.util.List g;
    private com.yunke.helper.citypicker.adapter.b h;

    private a()
    {
        return;
    }

    private a(androidx.fragment.app.Fragment p2)
    {
        this(p2.getActivity(), p2);
        this.c = new ref.WeakReference(p2.getChildFragmentManager());
        return;
    }

    private a(androidx.fragment.app.FragmentActivity p2)
    {
        this(p2, 0);
        this.c = new ref.WeakReference(p2.getSupportFragmentManager());
        return;
    }

    private a(androidx.fragment.app.FragmentActivity p2, androidx.fragment.app.Fragment p3)
    {
        this.a = new ref.WeakReference(p2);
        this.b = new ref.WeakReference(p3);
        return;
    }

    public static com.yunke.helper.citypicker.a b(androidx.fragment.app.Fragment p1)
    {
        return new com.yunke.helper.citypicker.a(p1);
    }

    public static com.yunke.helper.citypicker.a c(androidx.fragment.app.FragmentActivity p1)
    {
        return new com.yunke.helper.citypicker.a(p1);
    }

    public com.yunke.helper.citypicker.a a(boolean p1)
    {
        this.d = p1;
        return this;
    }

    public void d(y2.d p3, int p4)
    {
        com.yunke.helper.citypicker.CityPickerDialogFragment v0_4 = ((com.yunke.helper.citypicker.CityPickerDialogFragment) ((androidx.fragment.app.FragmentManager) this.c.get()).findFragmentByTag("CityPicker"));
        if (v0_4 != null) {
            v0_4.q(p3, p4);
        }
        return;
    }

    public com.yunke.helper.citypicker.a e(int p1)
    {
        this.e = p1;
        return this;
    }

    public com.yunke.helper.citypicker.a f(java.util.List p1)
    {
        this.g = p1;
        return this;
    }

    public com.yunke.helper.citypicker.a g(y2.d p1)
    {
        this.f = p1;
        return this;
    }

    public com.yunke.helper.citypicker.a h(com.yunke.helper.citypicker.adapter.b p1)
    {
        this.h = p1;
        return this;
    }

    public void i()
    {
        androidx.fragment.app.FragmentTransaction v0_6 = ((androidx.fragment.app.FragmentManager) this.c.get()).beginTransaction();
        com.yunke.helper.citypicker.CityPickerDialogFragment v1_0 = ((androidx.fragment.app.FragmentManager) this.c.get()).findFragmentByTag("CityPicker");
        if (v1_0 != null) {
            v0_6.remove(v1_0).commit();
            v0_6 = ((androidx.fragment.app.FragmentManager) this.c.get()).beginTransaction();
        }
        v0_6.addToBackStack(0);
        com.yunke.helper.citypicker.CityPickerDialogFragment v1_3 = com.yunke.helper.citypicker.CityPickerDialogFragment.s(this.d);
        v1_3.v(this.f);
        v1_3.u(this.g);
        v1_3.t(this.e);
        v1_3.setOnPickListener(this.h);
        v1_3.show(v0_6, "CityPicker");
        return;
    }
}
