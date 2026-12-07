package com.yunke.material.base.base;
public abstract class BaseFragment extends androidx.fragment.app.Fragment {
    private android.view.View a;

    public BaseFragment()
    {
        return;
    }

    protected abstract android.view.View m();

    public void n()
    {
        android.view.inputmethod.InputMethodManager v0_1 = this.requireActivity().getSystemService("input_method");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        android.view.inputmethod.InputMethodManager v0_2 = ((android.view.inputmethod.InputMethodManager) v0_1);
        if (this.requireActivity().getCurrentFocus() != null) {
            int v1_3;
            int v1_2 = this.requireActivity().getCurrentFocus();
            if (v1_2 == 0) {
                v1_3 = 0;
            } else {
                v1_3 = v1_2.getWindowToken();
            }
            v0_2.hideSoftInputFromWindow(v1_3, 0);
        }
        return;
    }

    protected abstract void o();

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        this.r();
        android.view.View v1_1 = this.m();
        this.a = v1_1;
        return v1_1;
    }

    public void onDestroyView()
    {
        super.onDestroyView();
        this.n();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.q();
        this.o();
        this.p();
        return;
    }

    protected void p()
    {
        return;
    }

    protected abstract void q();

    protected void r()
    {
        return;
    }
}
